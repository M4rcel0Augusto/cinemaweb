/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

document.addEventListener('DOMContentLoaded', () => {

    document
        .getElementById('btnCreateCombo')
        .addEventListener('click', () => {

            window.location.href = 'combo-create.html';

        });

    loadCombos();

});


async function loadCombos() {

    const tableBody =
        document.getElementById('comboTableBody');

    try {

        const response =
            await fetch('/api/combo/search');

        if (!response.ok) {
            throw new Error('Falha ao carregar combos.');
        }

        const combos =
            await response.json();

        renderCombos(combos);

    } catch (error) {

        console.error('Erro ao carregar combos:', error);

        tableBody.innerHTML = `
            <tr>
                <td colspan="3"
                    class="text-center text-danger py-4">

                    <i class="bi bi-exclamation-circle me-1"></i>

                    Erro ao carregar os combos.

                </td>
            </tr>
        `;
    }
}


function renderCombos(combos) {

    const tableBody =
        document.getElementById('comboTableBody');

    tableBody.innerHTML = '';

    combos.forEach((combo, index) => {

        const row =
            document.createElement('tr');

        row.classList.add(
            index % 2 === 0
                ? 'row-even'
                : 'row-odd'
        );

        row.innerHTML = `
            <td>${combo.name}</td>

            <td>
                R$ ${formatMoney(combo.price)}
            </td>

            <td>

                <button
                    class="btn btn-sm btn-primary me-2"
                    onclick="editCombo(${combo.id})">

                    <i class="bi bi-pencil"></i>
                    Editar

                </button>

                <button
                    class="btn btn-sm btn-danger"
                    onclick="deleteCombo(${combo.id})">

                    <i class="bi bi-trash"></i>
                    Excluir

                </button>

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


async function editCombo(id) {

    try {

        const response =
            await fetch(`/api/combo/${id}`);

        if (!response.ok) {
            throw new Error('Combo não encontrado.');
        }

        const combo =
            await response.json();


        selectedCombo = combo;


        document.getElementById('editComboId').value =
            combo.id;

        document.getElementById('editComboName').value =
            combo.name || '';

        document.getElementById('editComboPrice').value =
            combo.price ?? '';

        document.getElementById('editComboCost').textContent =
            `R$ ${formatMoney(combo.cost)}`;


        editComboModal.show();

    } catch (error) {

        console.error(
            'Erro ao carregar combo:',
            error
        );

        alert(
            'Erro ao carregar os dados do combo.'
        );
    }
}
async function saveCombo() {

    const id =
        document.getElementById('editComboId').value;

    const name =
        document.getElementById('editComboName')
            .value
            .trim();

    const price =
        Number(
            document.getElementById('editComboPrice').value
        );


    if (!name) {

        alert(
            'Informe o nome do combo.'
        );

        return;
    }


    if (
        Number.isNaN(price) ||
        price <= 0
    ) {

        alert(
            'Informe um preço válido.'
        );

        return;
    }


    const payload = {

        name: name,

        price: price,

        items: []

    };


    const button =
        document.getElementById('btnSaveCombo');

    button.disabled = true;


    try {

        const response =
            await fetch(`/api/combo/${id}`, {

                method: 'PUT',

                headers: {
                    'Content-Type':
                        'application/json'
                },

                body:
                    JSON.stringify(payload)

            });


        if (!response.ok) {

            throw new Error(
                await response.text()
            );
        }


        editComboModal.hide();

        await loadCombos();


    } catch (error) {

        console.error(
            'Erro ao atualizar combo:',
            error
        );

        alert(
            'Erro ao atualizar o combo.'
        );

    } finally {

        button.disabled = false;
    }
}

async function deleteCombo(id) {

    if (!confirm(
        `Tem certeza que deseja excluir o combo ID ${id}?`
    )) {
        return;
    }


    try {

        const response =
            await fetch(`/api/combo/${id}`, {
                method: 'DELETE'
            });


        if (!response.ok) {

            throw new Error(
                'Erro ao excluir combo.'
            );
        }


        tableManager.clearSelection();

        await loadCombos();


    } catch (error) {

        console.error(
            'Erro ao excluir combo:',
            error
        );

        alert(
            'Não foi possível excluir o combo.'
        );
    }
}


