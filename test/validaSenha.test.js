const test = require("node:test");
const assert = require("node:assert/strict");
const fs = require("node:fs");
const path = require("node:path");
const vm = require("node:vm");

const script = fs.readFileSync(path.join(__dirname, "../web/javaScript/validaSenha.js"), "utf8");

function indicador() {
    const barraSenha = {style: {}};
    const nivelSenha = {innerHTML: ""};
    const document = {getElementById: id => ({barraSenha, nivelSenha})[id]};
    const pagina = {document};
    vm.runInNewContext(script, pagina);
    return function conferir(senha, classe, largura, texto) {
        pagina.checa_seguranca(senha);
        assert.equal(barraSenha.className, classe);
        assert.equal(barraSenha.style.width, largura);
        assert.equal(nivelSenha.innerHTML, texto);
    };
}

test("senha curta permanece no primeiro nível até o quarto caractere", () => {
    const conferir = indicador();
    conferir("a1!", "nivel1", "25%", "Muito baixa");
    conferir("ab1!", "nivel3", "75%", "Boa");
});

test("comprimento, números e símbolos fazem a barra avançar", () => {
    const conferir = indicador();
    conferir("abcdef", "nivel1", "25%", "Muito baixa");
    conferir("abcdefg", "nivel2", "50%", "Baixa");
    conferir("abcdefg1", "nivel3", "75%", "Boa");
    conferir("abcdefg1!", "nivel4", "100%", "Excelente");
});

test("apagar a senha reduz a barra e limpa o texto", () => {
    const conferir = indicador();
    conferir("abc123!", "nivel4", "100%", "Excelente");
    conferir("abc123", "nivel2", "50%", "Baixa");
    conferir("", "nivel0", "0%", "");
});
