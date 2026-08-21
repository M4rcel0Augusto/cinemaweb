document.addEventListener(
    'DOMContentLoaded',
    loadCombo
);

function getComboIdFromUrl() {

    const parts =
        window.location.pathname.split('/');

    const index =
        parts.indexOf('view');

    if (
        index !== -1 &&
        parts[index + 1]
    ) {
        return parts[index + 1];
    }

    return null;
}

async function loadCombo() {

    const id =
        getComboIdFromUrl();

    if (!id) {

        window.location.href = '/combo';

        return;
    }

    try {

        const response =
            await fetch(
                `/api/combo/details/${id}`
            );

        if (!response.ok) {
            throw new Error(
                'Combo não encontrado.'
            );
        }

        const combo =
            await response.json();

        renderCombo(combo);

    } catch (error) {

        console.error(
            'Erro ao carregar combo:',
            error
        );

        alert(
            'Erro ao carregar o combo.'
        );

        window.location.href = '/combo';
    }
}

function renderCombo(combo) {

    document.getElementById(
        'comboTitle'
    ).innerHTML = `

        <i class="bi bi-boxes me-2"></i>

        ${combo.name} #${combo.id}
    `;

    document.getElementById(
        'comboPrice'
    ).textContent =
        `R$ ${formatMoney(combo.price)}`;

    const tableBody =
        document.getElementById(
            'comboItemsTableBody'
        );

    tableBody.innerHTML = '';

    combo.items.forEach(item => {

        const row =
            document.createElement('tr');

        row.innerHTML = `

            <td>
                ${item.productName}
            </td>

            <td>
                ${item.productType ?? '-'}
            </td>

            <td>
                ${item.size ?? '-'}
            </td>

            <td>
                ${item.quantity}
            </td>

            <td>
                R$ ${formatMoney(item.unitCost)}
            </td>

        `;

        tableBody.appendChild(row);
    });
}

function formatMoney(value) {

    return Number(value)
        .toFixed(2)
        .replace('.', ',');
}


