/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


document.addEventListener(
    'DOMContentLoaded',
    loadData
);


async function loadData() {

    const tableBody =
        document.getElementById(
            'dataTableBody'
        );


    try {

        const response =
            await fetch('/api/data');


        if (!response.ok) {

            throw new Error(
                'Erro ao carregar dados.'
            );

        }


        const data =
            await response.json();


        renderData(data);


    } catch (error) {

        console.error(
            'Erro ao carregar dados:',
            error
        );


        tableBody.innerHTML = `
            <tr>

                <td
                    colspan="4"
                    class="text-center text-danger py-4">

                    Erro ao carregar os dados.

                </td>

            </tr>
        `;
    }
}


function renderData(data) {

    const tableBody =
        document.getElementById(
            'dataTableBody'
        );


    tableBody.innerHTML = '';


    if (
        !data.months ||
        data.months.length === 0
    ) {

        tableBody.innerHTML = `
            <tr>

                <td
                    colspan="4"
                    class="text-center text-muted py-4">

                    Nenhum dado disponível.

                </td>

            </tr>
        `;

    } else {

        data.months.forEach(month => {

            const row =
                document.createElement('tr');


            row.innerHTML = `

                <td>
                    ${formatMonth(month.month)}
                </td>

                <td>
                    R$ ${formatMoney(month.revenue)}
                </td>

                <td>
                    R$ ${formatMoney(month.cost)}
                </td>

                <td class="fw-bold">
                    R$ ${formatMoney(month.profit)}
                </td>

            `;


            tableBody.appendChild(row);

        });
    }


    document.getElementById(
        'totalRevenue'
    ).textContent =
        `R$ ${formatMoney(data.totalRevenue)}`;


    document.getElementById(
        'totalCost'
    ).textContent =
        `R$ ${formatMoney(data.totalCost)}`;


    document.getElementById(
        'totalProfit'
    ).textContent =
        `R$ ${formatMoney(data.totalProfit)}`;
}


function formatMoney(value) {

    return Number(value || 0)
        .toFixed(2)
        .replace('.', ',');
}


function formatMonth(value) {

    if (!value) {
        return '-';
    }


    const parts =
        value.split('-');


    if (parts.length !== 2) {
        return value;
    }


    const year =
        parts[0];

    const month =
        Number(parts[1]);


    const months = [
        'Janeiro',
        'Fevereiro',
        'Março',
        'Abril',
        'Maio',
        'Junho',
        'Julho',
        'Agosto',
        'Setembro',
        'Outubro',
        'Novembro',
        'Dezembro'
    ];


    if (month < 1 || month > 12) {
        return value;
    }


    return `${months[month - 1]} de ${year}`;
}