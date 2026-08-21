/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

//à esquerda, a parte do combo.
//à direita, a parte de produtos que serão adicionados em combo
let productSelector;

document.addEventListener('DOMContentLoaded', async () => {

    productSelector = new ProductSelector({

        productTableBodyId: 'productTableBody',

        selectedTableBodyId: 'comboTableBody',

        addButtonId: 'btnAddToCombo',

        removeButtonId: 'btnRemoveFromCombo',

        selectedColumns: [
            'name',
            'type',
            'quantity'
        ],

        onTotalChange: updateComboCost
    });

    document.getElementById('btnCreateCombo').addEventListener('click', createCombo);

    await productSelector.loadProducts();
});


function updateComboCost(total) {

    document.getElementById('comboTotalCost').textContent =
        `R$ ${formatMoney(total)}`;
}


function formatMoney(value) {

    return Number(value).toFixed(2).replace('.', ',');
}


async function createCombo() {

    const name =
        document.getElementById('comboName').value.trim();

    if (!name) {
        alert('Informe o nome do combo.');
        return;
    }

    const items =
        productSelector.getRequestItems();

    if (items.length === 0) {
        alert('Adicione pelo menos um produto ao combo.');
        return;
    }

    const cost =
        productSelector.calculateTotal();

    const price = await askComboPrice(cost);

    if (price === null) {
        return;
    }

    const payload = {
        name: name,
        price: price,
        items: items
    };

    try {

        const response =
            await fetch('/api/combo/create', {
                method: 'POST',

                headers: {
                    'Content-Type': 'application/json'
                },

                body: JSON.stringify(payload)
            });

        if (!response.ok) {
            throw new Error(
                await response.text()
            );
        }

        window.location.href = '/combo';

    } catch (error) {

        console.error(
            'Erro ao criar combo:',
            error
        );

        alert('Erro ao criar o combo.');
    }
}


async function askComboPrice(cost) {

    const input = prompt(
        `Custo total do combo: R$ ${formatMoney(cost)}\n\n` +
        'Informe o preço de venda:'
    );

    if (input === null) {
        return null;
    }

    const price =
        Number(input.replace(',', '.'));

    if (
        Number.isNaN(price) ||
        price <= 0
    ) {
        alert('Informe um preço válido.');
        return null;
    }

    return price;
}