/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */


document.addEventListener('DOMContentLoaded', () => {
    loadMovies();
});

// RestController
const API_URL = '/api/movie';


function loadMovies() {
    fetch(API_URL)
        .then(response => {
            if (!response.ok) {
                throw new Error('Falha ao carregar a lista de filmes.');
            }
            return response.json();
        })
        .then(movies => renderTable(movies))
        .catch(error => console.error('Erro:', error));
}

/**
 * Desenha as linhas da tabela e aplica a zebragem por ID (Par = branco, Ímpar = cinza)
 */
function renderTable(movies) {
    const tableBody = document.getElementById('movieTableBody');
    tableBody.innerHTML = '';

    if (!movies || movies.length === 0) {
        tableBody.innerHTML = `
            <tr>
                <td colspan="5" class="text-center text-muted py-3">Nenhum filme cadastrado.</td>
            </tr>`;
        return;
    }

    movies.forEach(movie => {
        const row = document.createElement('tr');
        
        const isEven = movie.id % 2 === 0;
        row.classList.add(isEven ? 'row-even' : 'row-odd');

        row.innerHTML = `
            <td><strong>#${movie.id}</strong></td>
            <td>${movie.name || movie.title}</td>
            <td>${movie.duration ? movie.duration + ' min' : '-'}</td>
            <td>${movie.genre || '-'}</td>
            <td class="text-center">
                <button class="btn btn-warning btn-sm me-1" onclick="editMovie(${movie.id})">
                    Editar
                </button>
                <button class="btn btn-danger btn-sm" onclick="deleteMovie(${movie.id})">
                    Excluir
                </button>
            </td>
        `;
        tableBody.appendChild(row);
    });
}

//edit
function editMovie(id) {
    window.location.href = `/movie/edit/${id}`;
}

//delete
function deleteMovie(id) {
    if (confirm(`Tem certeza que deseja excluir o filme #${id}?`)) {
        fetch(`${API_URL}/${id}`, {
            method: 'DELETE'
        })
        .then(response => {
            if (response.ok) {
                
                loadMovies();
            } else {
                alert('Erro ao tentar excluir o filme.');
            }
        })
        .catch(error => console.error('Erro na requisição DELETE:', error));
    }
}