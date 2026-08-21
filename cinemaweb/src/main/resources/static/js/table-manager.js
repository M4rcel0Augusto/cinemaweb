
//Simula o getSelectedRow do java;
class TableManager {
    
    constructor(config) {
        this.tableBodyId = config.tableBodyId;
        this.selectedId = null;
    }

  
    selectRow(trElement, id) {
        // Se clicar na mesma linha que já está selecionada, desmarca
        if (this.selectedId === id) {
            trElement.classList.remove('table-selected');
            this.selectedId = null;
            return;
        }

        // Remove a seleção de todas as linhas
        const tableBody = document.getElementById(this.tableBodyId);
        if (tableBody) {
            tableBody.querySelectorAll('tr').forEach(tr => tr.classList.remove('table-selected'));
        }

        // Marca a nova linha
        trElement.classList.add('table-selected');
        this.selectedId = id;
    }

 
    clearSelection() {
        this.selectedId = null;
        const tableBody = document.getElementById(this.tableBodyId);
        if (tableBody) {
            tableBody.querySelectorAll('tr').forEach(tr => tr.classList.remove('table-selected'));
        }
    }

    //alert de linha não selecionada
    getSelectWarn(message = 'Por favor, selecione um item na tabela para realizar esta ação.') {
        if (!this.selectedId) {
            alert(message);
            return null;
        }
        return this.selectedId;
    }

   
    getSelectedId() {
        return this.selectedId;
    }
}

