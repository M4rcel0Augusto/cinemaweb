/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


let cart = [];

let screeningModal;

let stockAlertsMap = new Map();


document.addEventListener('DOMContentLoaded', async () => {

    const modalElement =
        document.getElementById('screeningModal');

    screeningModal =
        new bootstrap.Modal(modalElement);


    document
        .getElementById('saleItemType')
        .addEventListener(
            'change',
            changeItemType
        );


    document
        .getElementById('btnFinishSale')
        .addEventListener(
            'click',
            openScreeningModal
        );


    document
        .getElementById('btnConfirmSale')
        .addEventListener(
            'click',
            finishSale
        );


    await loadProducts();

});

async function loadProducts() {

    const tableBody =
        document.getElementById('productTableBody');

    try {

        const [productsResponse, alertsResponse] =
            await Promise.all([
                fetch('/api/product'),
                fetch('/api/stock-alert/search')
            ]);


        if (!productsResponse.ok) {

            throw new Error(
                'Erro ao carregar produtos.'
            );

        }


        const products =
            await productsResponse.json();


        if (alertsResponse.ok) {

            const alerts =
                await alertsResponse.json();

            stockAlertsMap.clear();

            alerts.forEach(alert => {

                stockAlertsMap.set(
                    Number(alert.productId),
                    alert
                );

            });
        }


        renderProducts(products);

    } catch (error) {

        console.error(error);

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="6"
                    class="text-center text-danger py-4">

                    Erro ao carregar produtos.

                </td>
            </tr>
        `;
    }
}


function renderProducts(products) {

    const tableBody =
        document.getElementById('productTableBody');

    tableBody.innerHTML = '';


    if (!products || products.length === 0) {

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="6"
                    class="text-center text-muted py-4">

                    Nenhum produto disponível.

                </td>
            </tr>
        `;

        return;
    }


    products.forEach((product, index) => {

        const row =
            document.createElement('tr');


        row.classList.add(
            index % 2 === 0
                ? 'row-even'
                : 'row-odd'
        );


        const alert =
            stockAlertsMap.get(
                Number(product.id)
            );


        let stockBadgeClass =
            'bg-secondary';


        if (alert) {

            if (alert.belowMinimum) {

                stockBadgeClass =
                    'bg-danger';

            } else {

                stockBadgeClass =
                    'bg-success';
            }
        }


        row.innerHTML = `

            <td>
                ${product.productName || '-'}
            </td>

            <td>
                ${product.size || '-'}
            </td>

            <td>

                <span class="badge ${stockBadgeClass}">
                    ${product.quantityInstock ?? 0}
                </span>

            </td>

            <td>
                ${product.productType || '-'}
            </td>

            <td>
                R$ ${formatMoney(product.unitPrice)}
            </td>

            <td>

                <button
                    class="btn btn-primary btn-sm"
                    onclick="addProduct(${product.id})">

                    <i class="bi bi-plus-lg"></i>

                </button>

            </td>

        `;


        tableBody.appendChild(row);

    });
}

async function loadCombos() {

    const tableBody =
        document.getElementById('comboTableBody');

    try {

        const response =
            await fetch('/api/combo/search');

        if (!response.ok) {

            throw new Error(
                'Erro ao carregar combos.'
            );

        }

        const combos =
            await response.json();

        renderCombos(combos);

    } catch (error) {

        console.error(error);

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="3"
                    class="text-center text-danger py-4">

                    Erro ao carregar combos.

                </td>
            </tr>
        `;
    }
}

function renderCombos(combos) {

    const tableBody =
        document.getElementById('comboTableBody');

    tableBody.innerHTML = '';


    if (!combos || combos.length === 0) {

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="3"
                    class="text-center text-muted py-4">

                    Nenhum combo disponível.

                </td>
            </tr>
        `;

        return;
    }


    combos.forEach((combo, index) => {

        const row =
            document.createElement('tr');


        row.classList.add(
            index % 2 === 0
                ? 'row-even'
                : 'row-odd'
        );


        row.innerHTML = `

            <td>
                ${combo.name || '-'}
            </td>

            <td>
                R$ ${formatMoney(combo.price)}
            </td>

            <td>

                <button
                    class="btn btn-primary btn-sm"
                    onclick="addCombo(${combo.id})">

                    <i class="bi bi-plus-lg"></i>

                </button>

            </td>

        `;


        tableBody.appendChild(row);

    });
}

//jCOmboBox
async function changeItemType(event) {

    const type =
        event.target.value;

    const productPanel =
        document.getElementById('productPanel');

    const comboPanel =
        document.getElementById('comboPanel');


    if (type === 'products') {

        productPanel.classList.remove('d-none');

        comboPanel.classList.add('d-none');

    } else {

        productPanel.classList.add('d-none');

        comboPanel.classList.remove('d-none');

        await loadCombos();

    }
}

function addProduct(id) {

    const existing =
        cart.find(
            item =>
                item.productId === id
        );


    if (existing) {

        existing.quantity++;

    } else {

        const row =
            [...document.querySelectorAll(
                '#productTableBody tr'
            )].find(
                row =>
                    row.querySelector(
                        `button[onclick="addProduct(${id})"]`
                    )
            );


        if (!row) {
            return;
        }


        const cells =
            row.querySelectorAll('td');


        const name =
            cells[0].textContent.trim();


        const priceText =
            cells[4].textContent
                .replace('R$', '')
                .replace(',', '.')
                .trim();


        cart.push({

            productId: id,

            comboId: null,

            name: name,

            price: Number(priceText),

            quantity: 1

        });

    }


    renderCart();
}

async function addCombo(id) {

    try {

        const response =
            await fetch(`/api/combo/${id}`);

        if (!response.ok) {

            throw new Error(
                'Combo não encontrado.'
            );

        }

        const combo =
            await response.json();


        const existing =
            cart.find(
                item =>
                    item.comboId === id
            );


        if (existing) {

            existing.quantity++;

        } else {

            cart.push({

                productId: null,

                comboId: id,

                name: combo.name,

                price: Number(combo.price),

                quantity: 1

            });

        }


        renderCart();

    } catch (error) {

        console.error(error);

        alert(
            'Não foi possível adicionar o combo.'
        );
    }
}

function renderCart() {

    const tableBody =
        document.getElementById('saleTableBody');

    tableBody.innerHTML = '';


    if (cart.length === 0) {

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="4"
                    class="text-center text-muted py-4">

                    Nenhum item adicionado.

                </td>
            </tr>
        `;

        updateSaleTotal();

        return;
    }


    cart.forEach((item, index) => {

        const row =
            document.createElement('tr');


        row.innerHTML = `

            <td>
                ${item.name}
            </td>

            <td>
                ${item.quantity}
            </td>

            <td>
                R$ ${formatMoney(
                    item.price * item.quantity
                )}
            </td>

            <td>

                <button
                    class="btn btn-danger btn-sm"
                    onclick="removeItem(${index})">

                    <i class="bi bi-dash-lg"></i>

                </button>

            </td>

        `;


        tableBody.appendChild(row);

    });


    updateSaleTotal();
}

function removeItem(index) {

    const item =
        cart[index];


    if (!item) {
        return;
    }


    if (item.quantity > 1) {

        item.quantity--;

    } else {

        cart.splice(index, 1);

    }


    renderCart();
}

function updateSaleTotal() {

    const total =
        cart.reduce(
            (sum, item) =>
                sum +
                item.price * item.quantity,
            0
        );


    document.getElementById(
        'saleTotal'
    ).textContent =
        `R$ ${formatMoney(total)}`;
}

function formatMoney(value) {

    return Number(value || 0)
        .toFixed(2)
        .replace('.', ',');
}

async function openScreeningModal() {

    if (cart.length === 0) {

        alert(
            'Adicione pelo menos um item à venda.'
        );

        return;
    }


    await loadScreenings();

    screeningModal.show();
}

async function loadScreenings() {

    const select =
        document.getElementById(
            'screeningSelect'
        );


    select.innerHTML = `
        <option value="">
            Carregando sessões...
        </option>
    `;


    try {

        const response =
            await fetch(
                '/api/screening/sale'
            );


        if (!response.ok) {

            throw new Error(
                'Erro ao carregar sessões.'
            );

        }


        const screenings =
            await response.json();


        select.innerHTML = `
            <option value="">
                Selecione uma sessão...
            </option>
        `;


        screenings.forEach(screening => {

            const option =
                document.createElement('option');


            option.value =
                screening.id;


            const start =
                new Date(
                    screening.start
                );


            const movieName =
                screening.movie?.title ||
                screening.movie?.name ||
                'Filme';


            option.textContent =
                `${movieName} - ${formatDateTime(start)}`;


            select.appendChild(option);

        });


        if (screenings.length === 0) {

            select.innerHTML = `
                <option value="">
                    Nenhuma sessão disponível.
                </option>
            `;
        }


    } catch (error) {

        console.error(error);

        select.innerHTML = `
            <option value="">
                Erro ao carregar sessões.
            </option>
        `;

    }
}

function formatDateTime(date) {

    return date.toLocaleString(
        'pt-BR',
        {
            dateStyle: 'short',
            timeStyle: 'short'
        }
    );
}

async function finishSale() {

    if (!cart || cart.length === 0) {

        alert('Adicione pelo menos um item à venda.');

        return;
    }

    const screeningId =
        document.getElementById('screeningSelect').value;

    if (!screeningId) {

        alert('Selecione uma sessão.');

        return;
    }


    const items = cart.map(item => {

        // Se possui comboId, é um combo
        if (item.comboId != null) {

            return {
                comboId: item.comboId,
                quantity: item.quantity
            };
        }

        // Caso contrário, é um produto
        return {
            productId: item.productId,
            quantity: item.quantity
        };
    });


    const payload = {

        screeningId: Number(screeningId),

        items: items
    };


    console.log(
        'Payload enviado para venda:',
        payload
    );


    try {

        const response =
            await fetch('/api/sale/create', {

                method: 'POST',

                headers: {
                    'Content-Type': 'application/json'
                },

                body:
                    JSON.stringify(payload)
            });


        if (!response.ok) {

            const errorText =
                await response.text();

            throw new Error(errorText);
        }


        const sale =
            await response.json();


        console.log(
            'Venda criada:',
            sale
        );


        alert('Venda realizada com sucesso!');


        
        window.location.href = '/sale';


    } catch (error) {

        console.error(
            'Erro ao realizar venda:',
            error
        );

        alert(
            'Erro ao realizar venda.'
        );
    }
}