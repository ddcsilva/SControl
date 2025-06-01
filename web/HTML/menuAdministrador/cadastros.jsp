<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN"
    "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">

<%
//Verifica se está logado
            if (session.getValue("sessaoUsuarioLogado") == null) {
                request.getSession().setAttribute("sessaoMensagem", "Você não está logado, utilize o formulário abaixo.");
                pageContext.forward("/HTML/erro/erro.jsp");
            }
%>

<html xmlns="http://www.w3.org/1999/xhtml">
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
        <title>.:: S-Control ::.</title>
        <link href="CSS/style.css" rel="stylesheet" type="text/css" />
    </head>
    <body>
        <!-- topo -->
        <div id="logo">
            <a href="#">S-Control</a>
        </div>
        <div id="logo_content">
            <a href="#">Caderneta Escolar Automatizada</a>
        </div>
        <div id="header">
            <div id="left_header"></div>
            <div id="right_header"></div>
        </div>
        <div id="menu">
            <ul>
                <li><a href="Controller.fwk?_action=HTML/menuAdministrador/administrador.jsp">Principal</a></li>
                <li><a href="Controller.fwk?_action=HTML/menuAdministrador/cadastros.jsp">Cadastros</a></li>
                <li><a href="Controller.fwk?_action=login.Logoff">Logoff</a></li>
            </ul>
        </div>
        <!--fim topo -->
        <!-- corpo -->
        <div id="content">
            <div id="content_top">
                <div id="content_top_left"></div>
                <div id="content_top_right"></div>
            </div>
            <div id="content_body">
                <div id="text">
                    <div id="text_top">
                        <div id="text_top_left"></div>
                        <div id="text_top_right"></div>
                    </div>
                    <div id="text_body">
                        <h1><center>Escolha o opção desejada:</center></h1>
                        <table align="center" border="0" cellpadding="0" cellspacing="0">
                            <tr>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.usuario.Listar"><img alt="Usuarios" src="imagens/usuarios.gif" border="0" /></a>
                                </td>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.curso.Listar"><img alt="Cursos" src="imagens/cursos.gif" border="0" /></a>
                                </td>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.disciplina.Listar"><img alt="Disciplinas" src="imagens/disciplinas.gif" border="0" /></a>
                                </td>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.turma.Listar"><img alt="Turmas" src="imagens/turmas.gif" border="0" /></a>
                                </td>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.modulo.Listar"><img alt="Modulos" src="imagens/modulos.gif" border="0" /></a>
                                </td>
                            </tr>
                        </table>
                        
                        <table align="center" border="0" cellpadding="0" cellspacing="0">
                            <tr>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.usuario.ListarAluno"><img alt="Modulos" src="imagens/alunoTurma.gif" border="0" /></a>
                                </td>
                                <td align="center">
                                    <a href="Controller.fwk?_action=cadastro.usuario.ListarProfessor"><img alt="Modulos" src="imagens/professorTurma.gif" border="0" /></a>
                                </td>
                            </tr>
                        </table>

                        <div id="foot_text"></div>
                    </div>
                    <div id="text_bottom">
                        <div id="text_bottom_left"></div>
                        <div id="text_bottom_right"></div>
                    </div>
                </div>
            </div>
            <div id="content_bottom">
                <div id="content_bottom_left"></div>
                <div id="content_bottom_right"></div>
            </div>
        </div>
        <!-- fim corpo -->
        <!-- rodapé -->
        <div id="footer">
            <div id="left_footer">
                &copy; Copyright 2010 <b>S-Control</b>
            </div>
            <div id="right_footer">
                Criado por Danilo e Lore
            </div>
        </div>
        <!-- fim rodapé -->
    </body>
</html>