document.addEventListener('DOMContentLoaded', () => {
    checkEditMode();

    const movieForm = document.getElementById('movieForm');
    movieForm.addEventListener('submit', handleFormSubmit);
});

const API_URL = '/api/movie';

/**
 * Verifica se a URL contém um ID para edição (ex: /movie/edit/5)
 * Se houver, busca os dados do filme na API e preenche o formulário.
 */
function checkEditMode() {
    const pathParts = window.location.pathname.split('/');
    const isEdit = pathParts.includes('edit');
    const id = pathParts[pathParts.length - 1];

    if (isEdit && !isNaN(id)) {
        document.getElementById('formTitle').innerText = 'Editar Filme #' + id;
        
        
        fetch(`${API_URL}/${id}`)
            .then(response => {
                if (!response.ok) throw new Error('Filme não encontrado.');
                return response.json();
            })
            .then(movie => {
                document.getElementById('movieId').value = movie.id;
                document.getElementById('name').value = movie.name || movie.title || '';
                document.getElementById('duration').value = movie.duration || '';
                document.getElementById('genre').value = movie.genre || '';
            })
            .catch(error => {
                alert(error.message);
                window.location.href = '/movie';
            });
    }
}

/**
 * 
 * Decide se envia POST (Criar) ou PUT (Atualizar).
 */
function handleFormSubmit(event) {
    event.preventDefault(); 

    const id = document.getElementById('movieId').value;
    const movieData = {
        name: document.getElementById('name').value,
        duration: parseInt(document.getElementById('duration').value),
        genre: document.getElementById('genre').value
    };

    // Se tiver ID -> PUT /movie/{id}, se não tiver ID -> POST /movie
    const isUpdate = id !== '';
    const url = isUpdate ? `${API_URL}/${id}` : API_URL;
    const method = isUpdate ? 'PUT' : 'POST';

    fetch(url, {
        method: method,
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(movieData)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error('Erro ao salvar os dados do filme.');
        }
        return response.json();
    })
    .then(() => {
        // Redireciona de volta para a tabela principal
        window.location.href = '/movie';
    })
    .catch(error => console.error('Erro na requisição:', error));
}


