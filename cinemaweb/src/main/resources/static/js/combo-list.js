let tableManager;
let editComboModal;


document.addEventListener('DOMContentLoaded', () => {

    tableManager = new TableManager({
        tableBodyId: 'comboTableBody'
    });


    // Inicializa o modal do Bootstrap
    const modalElement =
        document.getElementById('editComboModal');

    if (modalElement) {

        editComboModal =
            new bootstrap.Modal(modalElement);

    }


    // Criar combo
    const btnCreateCombo =
        document.getElementById('btnCreateCombo');

    if (btnCreateCombo) {

        btnCreateCombo.addEventListener(
            'click',
            () => {
                window.location.href = '/combo/create';
            }
        );

    }


    // Ver combo
    const btnViewCombo =
        document.getElementById('btnViewCombo');

    if (btnViewCombo) {

        btnViewCombo.addEventListener(
            'click',
            viewCombo
        );

    }


    // Salvar edição
    const btnSaveCombo =
        document.getElementById('btnSaveCombo');

    if (btnSaveCombo) {

        btnSaveCombo.addEventListener(
            'click',
            saveCombo
        );

    }


    loadCombos();

});


async function loadCombos() {

    const tableBody =
        document.getElementById('comboTableBody');

    try {

        const response =
            await fetch('/api/combo/search');

        if (!response.ok) {

            throw new Error(
                'Falha ao carregar combos.'
            );

        }

        const combos =
            await response.json();

        renderTable(combos);

    } catch (error) {

        console.error(
            'Erro ao carregar combos:',
            error
        );

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="4"
                    class="text-center text-danger py-4">

                    <i class="bi bi-exclamation-circle me-1"></i>

                    Erro ao carregar os combos.

                </td>
            </tr>
        `;
    }
}


function renderTable(combos) {

    const tableBody =
        document.getElementById('comboTableBody');

    tableBody.innerHTML = '';

    tableManager.clearSelection();


    if (!combos || combos.length === 0) {

        tableBody.innerHTML = `
            <tr>
                <td
                    colspan="4"
                    class="text-center text-muted py-4">

                    Nenhum combo cadastrado.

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

        row.dataset.id = combo.id;


        row.innerHTML = `
            <td>
                <strong>
                    #${combo.id}
                </strong>
            </td>

            <td>
                ${combo.name || '-'}
            </td>

            <td class="fw-bold text-success">
                R$ ${formatMoney(combo.price)}
            </td>

            <td
                class="text-center"
                onclick="event.stopPropagation()">

                <button
                    type="button"
                    class="btn btn-warning btn-sm me-1"
                    onclick="editCombo(${combo.id})">

                    <i class="bi bi-pencil-square me-1"></i>
                    Editar

                </button>

                <button
                    type="button"
                    class="btn btn-danger btn-sm"
                    onclick="deleteCombo(${combo.id})">

                    <i class="bi bi-trash me-1"></i>
                    Excluir

                </button>

            </td>
        `;


        row.addEventListener(
            'click',
            () => {

                tableManager.selectRow(
                    row,
                    combo.id
                );

            }
        );


        tableBody.appendChild(row);

    });
}


function formatMoney(value) {

    return Number(value || 0)
        .toFixed(2)
        .replace('.', ',');
}



async function editCombo(id) {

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


        document.getElementById('editComboId').value =
            combo.id;


        document.getElementById('editComboName').value =
            combo.name || '';


        document.getElementById('editComboPrice').value =
            combo.price ?? '';


        if (!editComboModal) {

            console.error(
                'Modal de edição não foi inicializado.'
            );

            return;
        }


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
        document
            .getElementById('editComboName')
            .value
            .trim();


    const price =
        Number(
            document
                .getElementById('editComboPrice')
                .value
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

        price: price

    };


    const button =
        document.getElementById('btnSaveCombo');

    button.disabled = true;


    try {

        const response =
            await fetch(
                `/api/combo/${id}`,
                {
                    method: 'PUT',

                    headers: {
                        'Content-Type':
                            'application/json'
                    },

                    body:
                        JSON.stringify(payload)
                }
            );


        if (!response.ok) {

            const errorText =
                await response.text();

            throw new Error(
                errorText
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

    const confirmed =
        confirm(
            `Tem certeza que deseja excluir o combo ID ${id}?`
        );


    if (!confirmed) {
        return;
    }


    try {

        const response =
            await fetch(
                `/api/combo/${id}`,
                {
                    method: 'DELETE'
                }
            );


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


function viewCombo() {

    const id =
        tableManager.getSelectWarn(
            'Selecione um combo para visualizar.'
        );


    if (!id) {
        return;
    }


    window.location.href =
        `/combo/view/${id}`;
}
