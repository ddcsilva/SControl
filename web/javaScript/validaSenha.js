// O servidor valida a senha. A barra apenas orienta o preenchimento.
function checa_seguranca(senha) {
    var niveis = ["", "Muito baixa", "Baixa", "Boa", "Excelente"];
    var barra = document.getElementById("barraSenha");
    var texto = document.getElementById("nivelSenha");
    var nivel = 0;

    if (senha.length > 0) {
        nivel = 1;
        if (senha.length >= 7) nivel++;
        if (/[a-z]/i.test(senha) && /[0-9]/.test(senha)) nivel++;
        if (/\W/.test(senha)) nivel++;
        if (senha.length < 4) nivel = 1;
    }

    barra.className = "nivel" + nivel;
    barra.style.width = (nivel * 25) + "%";
    if (texto.innerHTML != niveis[nivel]) texto.innerHTML = niveis[nivel];
}
