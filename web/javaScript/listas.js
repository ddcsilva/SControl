// Navegação das listas simples. O diário possui sua própria paginação no servidor.
(function () {
    function iniciar() {
        var menu = document.getElementById("menu");
        var corpo = document.getElementById("text_body");
        if (!corpo || !menu) return;
        var linhas = corpo.querySelectorAll("tr.registro, #relatorio tbody tr");
        var pagina = parseInt(menu.getAttribute("data-pagina"), 10) || 1;
        var letra = menu.getAttribute("data-letra");
        var total = Math.ceil(linhas.length / 10);
        var navegacao = document.createElement("div");
        navegacao.className = "paginas";

        function campo(form, nome, valor) {
            var input = form.elements[nome];
            if (!input) {
                input = document.createElement("input");
                input.type = "hidden";
                input.name = nome;
                form.appendChild(input);
            }
            input.value = valor;
        }

        function manterConsulta() {
            var links = corpo.querySelectorAll("tr.registro a[href], a.retorno");
            var forms = corpo.getElementsByTagName("form");
            var i, url;
            for (i = 0; i < links.length; i++) {
                url = links[i].href.replace(/&(paginaLista|letra)=[^&]*/g, "");
                links[i].href = url + "&paginaLista=" + pagina + (letra ? "&letra=" + letra : "");
            }
            for (i = 0; i < forms.length; i++) {
                if (pagina > 1 || forms[i].elements.paginaLista) campo(forms[i], "paginaLista", pagina);
                if (letra) campo(forms[i], "letra", letra);
            }
        }

        function botao(rotulo, destino) {
            var link = document.createElement("a");
            link.href = "#";
            link.appendChild(document.createTextNode(rotulo));
            link.onclick = function () {
                mostrar(destino);
                return false;
            };
            navegacao.appendChild(link);
        }

        function mostrar(numero) {
            pagina = Math.max(1, Math.min(numero, total));
            for (var i = 0; i < linhas.length; i++) {
                linhas[i].style.display = Math.floor(i / 10) + 1 === pagina ? "" : "none";
            }
            navegacao.innerHTML = "";
            if (pagina > 1) botao("Anterior", pagina - 1);
            navegacao.appendChild(document.createTextNode("P\u00e1gina " + pagina + " de " + total));
            if (pagina < total) botao("Pr\u00f3xima", pagina + 1);
            if (!corpo.querySelector(".caderneta")) manterConsulta();
        }

        if (total > 1) {
            var destino = corpo.querySelector(".caderneta") || corpo;
            destino.appendChild(navegacao);
            mostrar(pagina);
        } else if (!corpo.querySelector(".caderneta")) {
            manterConsulta();
        }
    }
    document.addEventListener("DOMContentLoaded", iniciar, false);
}());
