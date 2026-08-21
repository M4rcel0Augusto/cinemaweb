document.addEventListener('DOMContentLoaded', () => {
    const productId = getProductIdFromUrl();
    
    if (productId) {
        setupEditMode(productId);
    }

    initFormSubmit();
});


function getProductIdFromUrl() {
    const pathParts = window.location.pathname.split('/');
    const editIndex = pathParts.indexOf('edit');
    
    if (editIndex !== -1 && pathParts[editIndex + 1]) {
        return pathParts[editIndex + 1];
    }
    return null;
}


async function setupEditMode(id) {
    document.getElementById('formTitle').innerHTML = `<i class="bi bi-pencil-square me-2"></i>Editar Produto #${id}`;
    document.getElementById('productId').value = id;

    try {
        const response = await fetch(`/api/product/${id}`);
        if (!response.ok) throw new Error('Produto não encontrado');

        const product = await response.json();
        
     
        document.getElementById('productName').value = product.productName || '';
        document.getElementById('productType').value = product.productType || '';
        document.getElementById('size').value = product.size || '';
        document.getElementById('quantityInstock').value = product.quantityInstock ?? 0;
        document.getElementById('unitCost').value = product.unitCost ?? '';
        document.getElementById('unitPrice').value = product.unitPrice ?? '';

    } catch (error) {
        console.error('Erro ao carregar produto:', error);
        alert('Erro ao carregar dados do produto para edição.');
        window.location.href = '/product';
    }
}


function initFormSubmit() {
    const form = document.getElementById('productForm');

    form.addEventListener('submit', async (event) => {
        event.preventDefault();

        if (!form.checkValidity()) {
            form.classList.add('was-validated');
            return;
        }

        const id = document.getElementById('productId').value;
        const isEdit = Boolean(id);
        const sizeValue = document.getElementById('size').value;

       
        const productData = {
            
            productName: document.getElementById('productName').value,
            productType: document.getElementById('productType').value, // 'FOOD', 'DRINK', 'TICKET', 'OTHER'
            size: sizeValue !== "" ? sizeValue : null,                  // 'S', 'M', 'L', 'XL' ou null
            quantityInstock: parseInt(document.getElementById('quantityInstock').value) || 0,
            unitCost: parseFloat(document.getElementById('unitCost').value) || 0.0,
            unitPrice: parseFloat(document.getElementById('unitPrice').value) || 0.0
        };

        const url = isEdit ? `/api/product/${id}` : '/api/product';
        const method = isEdit ? 'PUT' : 'POST';

        const btnSave = document.getElementById('btnSave');
        btnSave.disabled = true;

        try {
            const response = await fetch(url, {
                method: method,
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(productData)
            });

            if (response.ok) {
                window.location.href = '/product';
            } else {
                alert(`Erro ao ${isEdit ? 'atualizar' : 'cadastrar'} produto.`);
                btnSave.disabled = false;
            }
        } catch (error) {
            console.error('Erro na requisição:', error);
            alert('Não foi possível conectar ao servidor.');
            btnSave.disabled = false;
        }
    });
}

