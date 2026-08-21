/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


/*
 * Será usado como um genêrico, pois parte
 * do código de Combo e Sale se repetirá. 
 */


class ProductSelector {

    constructor(config) {

        this.productTableBodyId = config.productTableBodyId;
        this.selectedTableBodyId = config.selectedTableBodyId;

        this.addButtonId = config.addButtonId;
        this.removeButtonId = config.removeButtonId;

        this.selectedColumns = config.selectedColumns || [];

        this.productsMap = new Map();
        this.selectedItems = new Map();

        this.productTableManager = new TableManager({
            tableBodyId: this.productTableBodyId
        });

        this.selectedTableManager = new TableManager({
            tableBodyId: this.selectedTableBodyId
        });

        this.onTotalChange =
            config.onTotalChange || (() => {});

        this.initializeEvents();
    }


    initializeEvents() {

        document
            .getElementById(this.addButtonId)
            .addEventListener('click', () => {
                this.addSelectedProduct();
            });

        document
            .getElementById(this.removeButtonId)
            .addEventListener('click', () => {
                this.removeSelectedProduct();
            });
    }


    async loadProducts() {

        const tableBody =
            document.getElementById(this.productTableBodyId);

        try {

            const response =
                await fetch('/api/product');

            if (!response.ok) {
                throw new Error(
                    'Falha ao carregar produtos.'
                );
            }

            const products =
                await response.json();

            this.renderProducts(products);

        } catch (error) {

            console.error(
                'Erro ao carregar produtos:',
                error
            );

            tableBody.innerHTML = `
                <tr>
                    <td colspan="6"
                        class="text-center text-danger py-4">
                        <i class="bi bi-exclamation-circle me-1"></i>
                        Erro ao carregar os produtos.
                    </td>
                </tr>
            `;
        }
    }


    renderProducts(products) {

    const tableBody =
        document.getElementById(this.productTableBodyId);

    tableBody.innerHTML = '';

    this.productsMap.clear();

    products.forEach((product, index) => {

        this.productsMap.set(product.id, product);

        const row =
            document.createElement('tr');

        row.dataset.id = product.id;

        row.classList.add(
            index % 2 === 0
                ? 'row-even'
                : 'row-odd'
        );

        row.innerHTML = `
            <td>${product.productName ?? '-'}</td>
            <td>${product.size ?? '-'}</td>
            <td>${product.quantityInstock ?? 0}</td>
            <td>${product.productType ?? '-'}</td>
            <td>R$ ${this.formatMoney(product.unitPrice)}</td>
            <td>R$ ${this.formatMoney(product.unitCost)}</td>
        `;

        row.addEventListener('click', () => {

            this.productTableManager.selectRow(
                row,
                product.id
            );

        });

        tableBody.appendChild(row);
    });
}


    addSelectedProduct() {

    const productId =
        this.productTableManager.getSelectWarn(
            'Selecione um produto para adicionar.'
        );

    if (!productId) {
        return;
    }

    const product =
        this.productsMap.get(productId);

    if (!product) {
        return;
    }

    const existingItem =
        this.selectedItems.get(productId);

    if (existingItem) {

        existingItem.quantity++;

    } else {

        this.selectedItems.set(productId, {
            productId: product.id,
            name: product.productName,
            type: product.productType,
            quantity: 1,
            unitCost: Number(product.unitCost)
        });
    }

    this.renderSelectedItems();

    this.productTableManager.clearSelection();
}


    renderSelectedItems() {

    const tableBody =
        document.getElementById(
            this.selectedTableBodyId
        );

    tableBody.innerHTML = '';

    this.selectedItems.forEach((item, index) => {

        const row =
            document.createElement('tr');

        row.dataset.id = item.productId;

        row.classList.add(
            index % 2 === 0
                ? 'row-even'
                : 'row-odd'
        );

        row.innerHTML =
            this.selectedColumns
                .map(column => {

                    if (column === 'name') {
                        return `<td>${item.name ?? '-'}</td>`;
                    }

                    if (column === 'type') {
                        return `<td>${item.type ?? '-'}</td>`;
                    }

                    if (column === 'quantity') {
                        return `<td>${item.quantity}</td>`;
                    }

                    return '<td>-</td>';
                })
                .join('');

        row.addEventListener('click', () => {

            this.selectedTableManager.selectRow(
                row,
                item.productId
            );

        });

        tableBody.appendChild(row);
    });

    this.onTotalChange(
        this.calculateTotal()
    );
}


    removeSelectedProduct() {

        const productId =
            this.selectedTableManager.getSelectWarn(
                'Selecione um produto do combo para remover.'
            );

        if (!productId) {
            return;
        }

        this.selectedItems.delete(productId);

        this.selectedTableManager.clearSelection();

        this.renderSelectedItems();
    }


    calculateTotal() {

        let total = 0;

        this.selectedItems.forEach(item => {

            total +=
                item.unitCost *
                item.quantity;
        });

        return total;
    }


    getItems() {

        return Array.from(
            this.selectedItems.values()
        );
    }


    getRequestItems() {

        return this.getItems().map(item => ({
            productId: item.productId,
            quantity: item.quantity
        }));
    }


    clear() {

        this.selectedItems.clear();

        this.productTableManager.clearSelection();

        this.selectedTableManager.clearSelection();

        this.renderSelectedItems();
    }


    formatMoney(value) {

        return Number(value).toFixed(2).replace('.', ',');
    }
}