/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


let tableManager;
let stockAlertsMap = new Map();
let stockModalInstance;

document.addEventListener('DOMContentLoaded', () => {

    tableManager = new TableManager({
        tableBodyId: 'productTableBody'
    });

    const modalElement = document.getElementById('stockAlertModal');

    if (modalElement) {
        stockModalInstance = new bootstrap.Modal(modalElement);
    }

    initEvents();
    loadData();
});


function initEvents() {

    const btnMinStock = document.getElementById('btnMinStock');
    const alertForm = document.getElementById('stockAlertForm');

    if (btnMinStock) {

        btnMinStock.addEventListener('click', async () => {

            const selectedId = tableManager.getSelectWarn(
                'Selecione um produto da lista para configurar o alerta.'
            );

            if (selectedId) {
                await openStockAlertModal(selectedId);
            }
        });
    }

    if (alertForm) {
        alertForm.addEventListener(
            'submit',
            handleAlertFormSubmit
        );
    }
}



async function openStockAlertModal(productId) {

    const modalProductId =
        document.getElementById('modalProductId');

    const modalAlertId =
        document.getElementById('modalAlertId');

    const modalProductName =
        document.getElementById('modalProductName');

    const minimumQuantityInput =
        document.getElementById('minimumQuantity');

    const helpText =
        document.getElementById('alertHelpText');


    // Limpa os campos
    modalProductId.value = productId;
    modalAlertId.value = '';
    minimumQuantityInput.value = '';


    try {

        

        const productRes =
            await fetch(`/api/product/${productId}`);

        if (!productRes.ok) {
            throw new Error('Produto não encontrado');
        }

        const product = await productRes.json();

        modalProductName.textContent =
            `${product.productName} (#${product.id})`;


        

        const existingAlert =
            stockAlertsMap.get(Number(productId));
   


        if (existingAlert) {

           
            modalAlertId.value = existingAlert.id;

            minimumQuantityInput.value =
                existingAlert.minimumQuantity;

            helpText.innerHTML = `
                <span class="text-info">
                    <i class="bi bi-info-circle me-1"></i>
                    Mínimo atual configurado:
                    <strong>
                        ${existingAlert.minimumQuantity} un
                    </strong>.
                </span>
            `;

        } else {

            helpText.textContent =
                'Este produto ainda não possui limite cadastrado. ' +
                'Informe um valor para criar o alerta.';
        }


        stockModalInstance.show();

    } catch (error) {

        console.error('Erro ao preparar modal:', error);
        alert('Erro ao carregar informações do produto.');
    }
}



async function handleAlertFormSubmit(event) {

    event.preventDefault();


    const productId =
        Number(
            document.getElementById('modalProductId').value
        );

    const alertId =
        document.getElementById('modalAlertId').value;

    const minQty =
        Number(
            document.getElementById('minimumQuantity').value
        );

    const isEdit = Boolean(alertId);

    const url = isEdit
        ? `/api/stock-alert/${alertId}`
        : '/api/stock-alert/define';

    const method = isEdit ? 'PUT' : 'POST';

    const payload = isEdit
        ? {
            minimumQuantity: minQty
          }
        : {
            productId: productId,
            minimumQuantity: minQty
          };

    console.log("Enviando:", payload);
    


    const btnSave = document.getElementById('btnSaveAlert');

    btnSave.disabled = true;


    try {

        const response = await fetch(url, {

            method: method,

            headers: {
                'Content-Type': 'application/json'
            },

            body: JSON.stringify(payload)
        });


        if (response.ok) {

            stockModalInstance.hide();

            // Atualiza tabela e Map
            await loadData();

        } else {

            const errorText =
                await response.text();

            console.error(
                'Erro retornado pelo servidor:',
                errorText
            );

            alert(
                'Erro ao salvar o alerta de estoque.'
            );
        }

    } catch (error) {

        console.error('Erro na requisição:',error);

        alert('Erro de conexão com o servidor.');

    } finally {

        btnSave.disabled = false;
    }
}





async function loadData() {
    const tableBody = document.getElementById('productTableBody');

    try {
        const [productsResponse, alertsResponse] = await Promise.allSettled([
            fetch('/api/product'),
            fetch('/api/stock-alert/search')
        ]);

        if (alertsResponse.status === 'fulfilled' && alertsResponse.value.ok) {
            const alerts = await alertsResponse.value.json();

            stockAlertsMap.clear();

            alerts.forEach(alert => {
                stockAlertsMap.set(alert.productId, alert);
            });
        }

        if (productsResponse.status === 'fulfilled' && productsResponse.value.ok) {
            const products = await productsResponse.value.json();
            renderTable(products);
        } else {
            throw new Error('Falha ao carregar produtos');
        }

    } catch (error) {
        console.error('Erro ao carregar dados:', error);

        tableBody.innerHTML = `
            <tr>
                <td colspan="8" class="text-center text-danger py-4">
                    <i class="bi bi-exclamation-circle me-1"></i>
                    Erro ao carregar os produtos.
                </td>
            </tr>`;
    }
}



function renderTable(products) {

    const tableBody = document.getElementById('productTableBody');


    tableBody.innerHTML = '';

    tableManager.clearSelection();


    if (!products || products.length === 0) {

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="8"
                    class="text-center text-muted py-4">
                    Nenhum produto cadastrado.
                </td>
            </tr>`;

        return;
    }


    products.forEach((product, index) => {

        const row =
            document.createElement('tr');


        const isEven = index % 2 === 0;
        row.classList.add(
            isEven
                ? 'row-even'
                : 'row-odd'
        );


        

        const unitCostFormatted =
            product.unitCost != null
                ? `R$ ${parseFloat(product.unitCost)
                    .toFixed(2)
                    .replace('.', ',')}`: 'N/A';


        const unitPriceFormatted =
            product.unitPrice != null
                ? `R$ ${parseFloat(product.unitPrice)
                    .toFixed(2)
                    .replace('.', ',')}` : 'R$ 0,00';


        
        const alert =
            stockAlertsMap.get(
                Number(product.id)
            );



        let stockBadgeClass = 'bg-secondary';


        if (alert) {

            if (alert.belowMinimum) {

                stockBadgeClass = 'bg-danger';

            } else {
                stockBadgeClass = 'bg-success';
            }
        }


        row.onclick = () => {

            tableManager.selectRow(
                row,
                product.id
            );
        };


        row.innerHTML = `
        
            <td>
                <strong>
                    #${product.id}
                </strong>
            </td>
            <td>
                ${product.productName || '-'}
            </td>
            <td>
                <span class="badge bg-info text-dark">
                    ${product.productType || '-'}
                </span>
            </td>
            <td>
                ${product.size || '-'}
            </td>
            <td>

                <span class="badge ${stockBadgeClass}">
                    ${product.quantityInstock ?? 0} un
                </span>
            </td>
            <td>
                ${unitCostFormatted}
            </td>
            <td class="fw-bold text-success">
                ${unitPriceFormatted}
            </td>
            <td
                class="text-center"
                onclick="event.stopPropagation()">

                <button
                    class="btn btn-warning btn-sm me-1"
                    onclick="editProduct(${product.id})" >
                    Editar
                </button>

                <button
                    class="btn btn-danger btn-sm"
                    onclick="deleteProduct(${product.id})">
                    Excluir
                </button>

            </td>`;

        tableBody.appendChild(row);
        
    });
}




function editProduct(id) {

    window.location.href = `/product/edit/${id}`;
}




function deleteProduct(id) {

    if (!confirm(
            `Tem certeza que deseja excluir o produto ID ${id}?`
        )
    ) {
        return;
    }


    fetch(`/api/product/${id}`,{
            method: 'DELETE'
        }
    )

    .then(response => {

        if (response.ok) {

            tableManager.clearSelection();

            loadData();

        } else {

            alert(
                'Erro ao excluir produto.'
            );
        }
    })

    .catch(error => {

        console.error('Erro:', error);
        alert(  'Não foi possível conectar ao servidor.');
    });
}