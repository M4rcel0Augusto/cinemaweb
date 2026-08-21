document.addEventListener('DOMContentLoaded', () => {
    const filterSelect = document.getElementById('filterSelect');
    
    // Carrega a tabela
    loadTable(filterSelect.value === 'true');

    // crrega alterações no filtro
    filterSelect.addEventListener('change', (e) => {
        const isUpcoming = e.target.value === 'true';
        loadTable(isUpcoming);
    });
});

function loadTable(filterUpcoming) {
    fetch(`/api/screening/list?upcoming=${filterUpcoming}`)
        .then(response => {
            if (!response.ok) {
                throw new Error('Erro na requisição ao buscar sessões.');
            }
            return response.json();
        })
        .then(screenings => fillTable(screenings))
        .catch(error => {
            console.error('Erro:', error);
            alert('Não foi possível carregar a lista de sessões.');
        });
}

function fillTable(screenings) {
    const tbody = document.getElementById('screeningTableBody');
    tbody.innerHTML = '';

    if (!screenings || screenings.length === 0) {
        tbody.innerHTML = `
            <tr>
                <td colspan="5" class="text-center text-muted py-4">
                    Nenhuma sessão encontrada.
                </td>
            </tr>`;
        return;
    }

    let rowsHtml = '';
    screenings.forEach(s => {
        const movieName = s.movie ? s.movie.name : 'Sem Filme';

        rowsHtml += `
            <tr>
                <td><strong>${s.id}</strong></td>
                <td>${escapeHtml(movieName)}</td>
                <td>${formatDateTime(s.start)}</td>
                <td>${formatDateTime(s.end)}</td>
                <td class="text-end">
                    
                    <button class="btn btn-sm btn-outline-danger" onclick="deleteScreening(${s.id})">
                        <i class="bi bi-trash"></i> Excluir
                    </button>
                </td>
            </tr>
        `;
    });
    tbody.innerHTML = rowsHtml;
}

function deleteScreening(id) {
    if (confirm(`Deseja mesmo excluir a sessão ID ${id}?`)) {
      
        fetch(`/api/screening/${id}`, {
            method: 'DELETE'
        })
        .then(response => {
            if (response.ok) {
                alert('Sessão deletada com sucesso!');
                const filterSelect = document.getElementById('filterSelect');
                loadTable(filterSelect.value === 'true');
            } else {
                alert('Erro ao excluir a sessão.');
            }
        })
        .catch(error => {
            console.error('Erro:', error);
            alert('Não foi possível executar a exclusão.');
        });
    }
}





function formatDateTime(isoString) {
    if (!isoString) return '-';
    const date = new Date(isoString);
    
    return date.toLocaleString('pt-BR', {
        day: '2-digit',
        month: '2-digit',
        year: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

//Previne XSS
function escapeHtml(text) {
    if (!text) return '';
    return text
        .replace(/&/g, "&amp;")
        .replace(/</g, "&lt;")
        .replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;")
        .replace(/'/g, "&#039;");
}


