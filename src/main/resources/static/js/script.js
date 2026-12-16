// Confirma antes de excluir
document.querySelectorAll('.form-excluir').forEach(function (form) {
    form.addEventListener('submit', function (e) {
        if (!confirm('Tem certeza que deseja excluir este chamado?')) {
            e.preventDefault();
        }
    });
});

// Filtro de busca na tabela
const busca = document.getElementById('busca');
if (busca) {
    busca.addEventListener('input', function () {
        const termo = busca.value.toLowerCase();
        document.querySelectorAll('#tabela-chamados tr').forEach(function (linha) {
            linha.style.display = linha.textContent.toLowerCase().includes(termo) ? '' : 'none';
        });
    });
}