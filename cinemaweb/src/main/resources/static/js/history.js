let tableManager;
let refundModal;

let historyItems = [];


document.addEventListener('DOMContentLoaded', () => {

    tableManager = new TableManager({
        tableBodyId: 'historyTableBody'
    });


    const modalElement =
        document.getElementById('refundModal');

    if (modalElement) {

        refundModal =
            new bootstrap.Modal(modalElement);

    }


    const btnBack =
        document.getElementById('btnBack');

    if (btnBack) {

        btnBack.addEventListener(
            'click',
            () => {

                window.location.href =
                    '/menu';

            }
        );
    }


    const btnRefund =
        document.getElementById('btnRefund');

    if (btnRefund) {

        btnRefund.addEventListener(
            'click',
            openRefundModal
        );
    }


    const btnConfirmRefund =
        document.getElementById('btnConfirmRefund');

    if (btnConfirmRefund) {

        btnConfirmRefund.addEventListener(
            'click',
            confirmRefund
        );
    }


    loadHistory();

});




async function loadHistory() {

    const tableBody =
        document.getElementById(
            'historyTableBody'
        );


    try {

        const response =
            await fetch('/api/history/list');


        if (!response.ok) {

            throw new Error(
                'Erro ao carregar histórico.'
            );
        }


        historyItems =
            await response.json();


        renderHistory(historyItems);


    } catch (error) {

        console.error(
            'Erro ao carregar histórico:',
            error
        );


        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="9"
                    class="text-center text-danger py-4">

                    Erro ao carregar histórico.

                </td>
            </tr>
        `;
    }
}



function renderHistory(items) {

    const tableBody =
        document.getElementById(
            'historyTableBody'
        );


    tableBody.innerHTML = '';


    tableManager.clearSelection();


    if (!items || items.length === 0) {

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="9"
                    class="text-center text-muted py-4">

                    Nenhum item vendido.

                </td>
            </tr>
        `;

        return;
    }


    items.forEach((item, index) => {

        const row =
            document.createElement('tr');


 
        row.classList.add(
            index % 2 === 0
                ? 'row-even'
                : 'row-odd'
        );


  

        row.innerHTML = `

            <td>
                <strong>
                    #${item.id}
                </strong>
            </td>

            <td>
                #${item.saleId ?? '-'}
            </td>

            <td>
                ${formatDateTime(
                    item.saleDateTime
                )}
            </td>

            <td>
                ${
                    item.comboId != null
                        ? item.comboName || '-'
                        : item.productName || '-'
                }
            </td>

            <td>
                ${
                    item.comboId != null
                        ? 'Combo'
                        : 'Produto'
                }
            </td>

            <td>
                ${item.quantity}
            </td>

            <td>
                ${item.refundQuantity ?? 0}
            </td>

            <td>
                R$ ${formatMoney(item.unitPrice)}
            </td>

            <td>
                R$ ${formatMoney(item.unitCost)}
            </td>

        `;




        row.addEventListener(
            'click',
            () => {

                tableManager.selectRow(
                    row,
                    item.id
                );

            }
        );


        tableBody.appendChild(row);

    });
}




function openRefundModal() {

    const id =
        tableManager.getSelectWarn(
            'Selecione um item para reembolsar.'
        );


    if (!id) {
        return;
    }




    const item =
        historyItems.find(
            historyItem =>
                historyItem.id === id
        );


    if (!item) {

        alert(
            'Não foi possível encontrar o item selecionado.'
        );

        return;
    }




    if (item.comboId != null) {

        alert(
            'Combos não podem ser reembolsados.'
        );

        return;
    }


    const refunded =
        item.refundQuantity ?? 0;


    const available =
        item.quantity - refunded;


    if (available <= 0) {

        alert(
            'Este item já foi totalmente reembolsado.'
        );

        return;
    }


    document.getElementById(
        'refundItemId'
    ).value =
        item.id;


    document.getElementById(
        'refundItemName'
    ).value =
        item.productName || '-';


    document.getElementById(
        'refundSoldQuantity'
    ).value =
        item.quantity;


    document.getElementById(
        'refundAlreadyQuantity'
    ).value =
        refunded;


    document.getElementById(
        'refundAvailableQuantity'
    ).value =
        available;


    const quantityInput =
        document.getElementById(
            'refundQuantity'
        );


    quantityInput.value = 1;

    quantityInput.min = 1;

    quantityInput.max = available;


    refundModal.show();
}



async function confirmRefund() {

    const id =
        Number(
            document.getElementById(
                'refundItemId'
            ).value
        );


    const quantity =
        Number(
            document.getElementById(
                'refundQuantity'
            ).value
        );


    const available =
        Number(
            document.getElementById(
                'refundAvailableQuantity'
            ).value
        );


    if (!id) {

        alert(
            'Item inválido.'
        );

        return;
    }


    if (
        !Number.isInteger(quantity) ||
        quantity <= 0
    ) {

        alert(
            'Informe uma quantidade válida.'
        );

        return;
    }


    if (quantity > available) {

        alert(
            'A quantidade informada é maior que a quantidade disponível para reembolso.'
        );

        return;
    }


    const button =
        document.getElementById(
            'btnConfirmRefund'
        );


    button.disabled = true;


    try {

        const response =
            await fetch(
                `/api/history/${id}/refund`,
                {
                    method: 'PUT',

                    headers: {
                        'Content-Type':
                            'application/json'
                    },

                    body: JSON.stringify({
                        quantity: quantity
                    })
                }
            );


        if (!response.ok) {

            const errorText =
                await response.text();

            throw new Error(
                errorText
            );
        }


      

        button.blur();


        refundModal.hide();


        await loadHistory();


    } catch (error) {

        console.error(
            'Erro ao realizar refund:',
            error
        );


        alert(
            'Erro ao realizar o reembolso.'
        );


    } finally {

        button.disabled = false;

    }
}



function formatMoney(value) {

    return Number(value || 0)
        .toFixed(2)
        .replace('.', ',');
}


function formatDateTime(value) {

    if (!value) {
        return '-';
    }


    const date =
        new Date(value);


    if (Number.isNaN(date.getTime())) {
        return '-';
    }


    return date.toLocaleString(
        'pt-BR',
        {
            dateStyle: 'short',
            timeStyle: 'short'
        }
    );
}