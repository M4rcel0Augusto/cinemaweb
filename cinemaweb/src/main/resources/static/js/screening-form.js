/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */
document.addEventListener('DOMContentLoaded', () => {
    loadMovies();

    const form = document.getElementById('screeningForm');
    form.addEventListener('submit', handleFormSubmit);
});

//faz a listagem dos filmes
function loadMovies() {
    console.log("Iniciando busca de filmes em /api/movie...");
    fetch('/api/movie') 
        .then(response => {
            console.log("Status da resposta da API:", response.status);
            if (!response.ok) {
                throw new Error('Erro ao carregar lista de filmes.');
            }
            return response.json();
        })
        .then(movies => {
            const select = document.getElementById('movieSelect');
            select.innerHTML = '<option value="">Selecione um filme...</option>';

            if (!movies || movies.length === 0) {
                select.innerHTML = '<option value="">Nenhum filme cadastrado</option>';
                return;
            }

            movies.forEach(movie => {
                const option = document.createElement('option');
                option.value = movie.id;

                
                const movieName = movie.name || movie.title || 'Filme sem nome';
                const duration = movie.duration ? `${movie.duration} min` : '';

                option.textContent = duration ? `${movieName} (${duration})` : movieName;
                select.appendChild(option);
            });
        })
        .catch(error => {
            console.error('Erro:', error);
            alert('Não foi possível carregar os filmes. Verifique o endpoint /api/movie.');
        });
}


function handleFormSubmit(event) {
    event.preventDefault();

    const movieSelect = document.getElementById('movieSelect');
    const movieId = movieSelect ? movieSelect.value : null;
    let startValue = document.getElementById('startTime').value;

    console.log('ID do Filme selecionado:', movieId); 

    if (!movieId || movieId === "" || isNaN(movieId)) {
        alert('Por favor, selecione um filme válido!');
        return;
    }

    if (!startValue) {
        alert('Por favor, selecione a data e horário!');
        return;
    }

    
    if (startValue.length === 16) {
        startValue += ':00';
    }

    
    const screeningPayload = {
        movie: {
            id: parseInt(movieId, 10)
        },
        start: startValue
    };

    console.log('Payload sendo enviado:', JSON.stringify(screeningPayload));

    fetch('/api/screening', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(screeningPayload)
    })
    .then(async response => {
        if (response.ok) {
            alert('Sessão cadastrada com sucesso!');
            window.location.href = '/screening'; 
        } else {
            const errorText = await response.text();
            console.error('Erro retornado pelo backend:', response.status, errorText);
            alert(`Erro ao cadastrar sessão (Status ${response.status}). Verifique o console.`);
        }
    })
    .catch(error => {
        console.error('Erro na requisição:', error);
        alert('Ocorreu um erro ao conectar com o servidor.');
    });
}