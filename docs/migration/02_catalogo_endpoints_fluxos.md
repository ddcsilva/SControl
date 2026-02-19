# Catalogo de Endpoints e Fluxos

## Contrato de roteamento
- `Controller.fwk` aceita GET e POST e resolve `_action` para classes em `br.scontrol.actions.*` ou JSP/HTML.
- `Ajax.ajx` esta mapeado no `web.xml`, mas sem implementacoes `ActionAjax` concretas encontradas.

## Endpoints de action

| Endpoint | Metodo efetivo | Inputs | Sessao (read) | Validacoes | Erros | Saida/transicao | Efeitos colaterais |
|---|---|---|---|---|---|---|---|
| `Controller.fwk?_action=cadastro.alunofalta.ConsultaFalta` | POST principal (GET suportado) | modulo | user | validacao_implicita | - | HTML/menuAluno/listarFaltas.jsp | session_set |
| `Controller.fwk?_action=cadastro.alunofalta.ListarModulos` | GET principal (POST suportado) | - | - | validacao_implicita | - | HTML/menuAluno/listarModulos.jsp | session_set |
| `Controller.fwk?_action=cadastro.alunonota.ConsultarNota` | POST principal (GET suportado) | modulo | user | validacao_implicita | - | HTML/menuAluno/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.alunonota.ListarModulos` | GET principal (POST suportado) | - | - | validacao_implicita | - | HTML/menuAluno/listarModulosNota.jsp | session_set |
| `Controller.fwk?_action=cadastro.alunoturma.Alterar` | GET/POST (sem exposição direta em JSP) | codigoAlunoTurma | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAlunoTurma/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.alunoturma.Excluir` | GET principal (POST suportado) | codigoAlunoTurma | - | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.usuario.ListarAluno | db_write;session_set |
| `Controller.fwk?_action=cadastro.alunoturma.Gravar` | POST principal (GET suportado) | aluno;codigoAlunoTurma;codigoModificacao;turma | - | Turma jÃ¡ cadastrada para este Aluno! | Turma jÃ¡ cadastrada para este Aluno! | Controller.fwk?_action=HTML/menuAlunoTurma/formulario.jsp | Controller.fwk?_action=cadastro.usuario.ListarAluno | db_write;session_set |
| `Controller.fwk?_action=cadastro.alunoturma.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAlunoTurma/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.alunoturma.Listar` | GET principal (POST suportado) | codigoUsuario;nome | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAlunoTurma/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.chave.Alterar` | GET principal (POST suportado) | codigoChave | - | validacao_implicita | - | HTML/menuDiario/alterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.chave.Excluir` | GET/POST (sem exposição direta em JSP) | codigoChave | - | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.chave.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.chave.Gravar` | POST principal (GET suportado) | codigoChave;data;disciplina;modulo;turma | - | Data invÃ¡lida! | Data invÃ¡lida! | Controller.fwk?_action=HTML/menuDiario/formulario.jsp | Controller.fwk?_action=cadastro.conteudo.Inserir | db_write;session_set |
| `Controller.fwk?_action=cadastro.chave.Gravar2` | GET/POST (misto) | codigoChave;data;disciplina;modulo;turma | - | Data invÃ¡lida! | Data invÃ¡lida! | Controller.fwk?_action=HTML/menuProfessor/diario.jsp | Controller.fwk?_action=cadastro.chave.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.chave.Inserir` | GET/POST (misto) | - | - | validacao_implicita | - | HTML/menuDiario/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.chave.Listar` | GET/POST (misto) | data;disciplina;modulo;turma | - | Data invÃ¡lida! | Data invÃ¡lida! | HTML/menuDiario/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.chave.ListarMes` | GET principal (POST suportado) | - | - | validacao_implicita | - | HTML/menuDiario/listarMes.jsp | session_set |
| `Controller.fwk?_action=cadastro.conteudo.Alterar` | GET principal (POST suportado) | codigoConteudo | - | validacao_implicita | - | HTML/menuConteudo/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.conteudo.Excluir` | GET principal (POST suportado) | codigoConteudo | - | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.conteudo.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.conteudo.Gravar` | POST principal (GET suportado) | chave_fk;codigoConteudo;conteudo;observacao;usuario_fk | - | Campo CONTEÃDO Ã© obrigatÃ³rio | Campo CONTEÃDO Ã© obrigatÃ³rio | Controller.fwk?_action=HTML/menuConteudo/formulario.jsp | Controller.fwk?_action=cadastro.conteudo.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.conteudo.GravarAlteracao` | POST principal (GET suportado) | codigoConteudo;conteudo;observacao | - | Campo CONTEÃDO Ã© obrigatÃ³rio | Campo CONTEÃDO Ã© obrigatÃ³rio | Controller.fwk?_action=HTML/menuConteudo/formulario.jsp | Controller.fwk?_action=cadastro.conteudo.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.conteudo.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuConteudo/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.conteudo.Listar` | GET/POST (misto) | mesEscolhido | sessaoUsuarioCodigo | validacao_implicita | - | Controller.fwk?_action=/HTML/menuConteudo/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.conteudo.ListarMes` | GET/POST (sem exposição direta em JSP) | mesEscolhido | sessaoUsuarioCodigo | validacao_implicita | - | Controller.fwk?_action=/HTML/menuConteudo/listarMes.jsp | session_set |
| `Controller.fwk?_action=cadastro.conteudo.Selecionar` | GET/POST (sem exposição direta em JSP) | codigoConteudo | - | validacao_implicita | - | HTML/menuConteudo/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.curso.Alterar` | GET principal (POST suportado) | codigoCurso | - | validacao_implicita | - | HTML/menuCurso/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.curso.AtivarDesativar` | GET principal (POST suportado) | - | cursoDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.curso.Listar | db_write |
| `Controller.fwk?_action=cadastro.curso.Excluir` | GET/POST (misto) | - | cursoDTO | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.curso.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.curso.Gravar` | POST principal (GET suportado) | ativo;codigoCurso;codigoModificacao;curso;duracaoCurso;modalidadeCurso | - | Campo CURSO deve conter mais de 2 caracteres | Campo CURSO Ã© obrigatÃ³rio | Campo MODALIDADE Ã© obrigatÃ³rio | Curso jÃ¡ cadastrado! | Campo CURSO deve conter mais de 2 caracteres | Campo CURSO Ã© obrigatÃ³rio | Campo MODALIDADE Ã© obrigatÃ³rio | Curso jÃ¡ cadastrado! | Controller.fwk?_action=HTML/menuCurso/formulario.jsp | Controller.fwk?_action=cadastro.curso.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.curso.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuCurso/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.curso.Listar` | GET principal (POST suportado) | letra | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuCurso/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.curso.Selecionar` | GET principal (POST suportado) | codigoCurso | - | validacao_implicita | - | HTML/menuCurso/descricao.jsp | session_set |
| `Controller.fwk?_action=cadastro.cursodisciplina.Alterar` | GET/POST (sem exposição direta em JSP) | codigoCursoDisciplina | - | validacao_implicita | - | HTML/menuCursoDisciplina/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.cursodisciplina.Excluir` | GET principal (POST suportado) | codigoCursoDisciplina | - | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.cursodisciplina.ListarCurso | db_write;session_set |
| `Controller.fwk?_action=cadastro.cursodisciplina.Gravar` | POST principal (GET suportado) | codigoCursoDisciplina;curso;disciplina | - | validacao_implicita | - | Controller.fwk?_action=HTML/menuCursoDisciplina/formulario.jsp | Controller.fwk?_action=cadastro.cursodisciplina.ListarCurso | db_write;session_set |
| `Controller.fwk?_action=cadastro.cursodisciplina.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuCursoDisciplina/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.cursodisciplina.Listar` | GET principal (POST suportado) | codigoCurso;curso | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuCursoDisciplina/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.cursodisciplina.ListarCurso` | GET/POST (sem exposição direta em JSP) | letra | - | validacao_implicita | - | HTML/menuCurso/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.disciplina.Alterar` | GET principal (POST suportado) | codigoDisciplina | - | validacao_implicita | - | HTML/menuDisciplina/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.disciplina.AtivarDesativar` | GET principal (POST suportado) | - | disciplinaDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.disciplina.Listar | db_write |
| `Controller.fwk?_action=cadastro.disciplina.Excluir` | GET/POST (misto) | - | disciplinaDTO | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.disciplina.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.disciplina.Gravar` | POST principal (GET suportado) | ativo;codigoDisciplina;codigoModificacao;disciplina;siglaDisciplina | - | Campo DISCIPLINA Ã© obrigatÃ³rio | Disciplina jÃ¡ cadastrada! | Campo DISCIPLINA Ã© obrigatÃ³rio | Disciplina jÃ¡ cadastrada! | Controller.fwk?_action=HTML/menuDisciplina/formulario.jsp | Controller.fwk?_action=cadastro.disciplina.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.disciplina.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuDisciplina/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.disciplina.Listar` | GET principal (POST suportado) | letra | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuDisciplina/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.disciplina.Selecionar` | GET principal (POST suportado) | codigoDisciplina | - | validacao_implicita | - | HTML/menuDisciplina/descricao.jsp | session_set |
| `Controller.fwk?_action=cadastro.modulo.Alterar` | GET principal (POST suportado) | codigoModulo | - | validacao_implicita | - | HTML/menuModulo/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.modulo.AtivarDesativar` | GET principal (POST suportado) | - | moduloDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.modulo.Listar | db_write |
| `Controller.fwk?_action=cadastro.modulo.Excluir` | GET/POST (misto) | - | moduloDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.modulo.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.modulo.Gravar` | POST principal (GET suportado) | ativo;codigoModificacao;codigoModulo;modulo | - | Campo MODULO Ã© obrigatÃ³rio | MÃ³dulo jÃ¡ cadastrado! | Campo MODULO Ã© obrigatÃ³rio | MÃ³dulo jÃ¡ cadastrado! | Controller.fwk?_action=HTML/menuModulo/formulario.jsp | Controller.fwk?_action=cadastro.modulo.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.modulo.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuModulo/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.modulo.Listar` | GET principal (POST suportado) | letra | - | validacao_implicita | - | HTML/menuModulo/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.modulo.Selecionar` | GET principal (POST suportado) | codigoModulo | - | validacao_implicita | - | HTML/menuModulo/descricao.jsp | session_set |
| `Controller.fwk?_action=cadastro.nota.Alterar` | GET principal (POST suportado) | codigoNota | - | validacao_implicita | - | HTML/menuNota/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.nota.AlterarNota` | POST principal (GET suportado) | codigoNota;nota | - | validacao_implicita | - | Controller.fwk?_action=HTML/menuProfessor/selecao.jsp | HTML/menuNota/selecao.jsp | db_write;session_set |
| `Controller.fwk?_action=cadastro.nota.Excluir` | GET/POST (sem exposição direta em JSP) | - | notaDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.nota.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.nota.Inserir` | POST principal (GET suportado) | curso;disciplina;tamanho;turma | - | validacao_implicita | - | HTML/menuNota/listarNotas.jsp | db_write;session_set |
| `Controller.fwk?_action=cadastro.nota.InserirNotas` | GET principal (POST suportado) | - | usuarioDTO | validacao_implicita | - | HTML/menuNota/formularioLancarNotas.jsp | session_set |
| `Controller.fwk?_action=cadastro.nota.Listar` | GET/POST (misto) | curso;disciplina;turma | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuNota/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.nota.ListarAlunos` | POST principal (GET suportado) | curso;disciplina;turma | usuarioDTO | validacao_implicita | - | HTML/menuNota/listarAlunos.jsp | session_set |
| `Controller.fwk?_action=cadastro.nota.ListarNotas` | GET principal (POST suportado) | - | usuarioDTO | validacao_implicita | - | HTML/menuNota/formularioConsultarNotas.jsp | session_set |
| `Controller.fwk?_action=cadastro.presenca.Alterar` | GET principal (POST suportado) | codigoPresenca | - | validacao_implicita | - | HTML/menuFrequencia/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.presenca.Excluir` | GET principal (POST suportado) | codigoPresenca | - | validacao_implicita | - | Controller.fwk?_action=cadastro.presenca.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.presenca.Gravar` | POST principal (GET suportado) | codigoChave;codigoPresenca;codigoUsuario;presenca;total_aula | - | validacao_implicita | - | Controller.fwk?_action=cadastro.presenca.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.presenca.Inserir` | POST principal (GET suportado) | codigoChave;disciplina;tamanho | - | validacao_implicita | - | HTML/menuFrequencia/listarPresenca.jsp | db_write;session_set |
| `Controller.fwk?_action=cadastro.presenca.Listar` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | HTML/menuFrequencia/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.presenca.ListarAlunos` | POST principal (GET suportado) | codigoChave;codigoTurma | - | validacao_implicita | - | HTML/menuFrequencia/listarAlunos.jsp | session_set |
| `Controller.fwk?_action=cadastro.professorturma.Alterar` | GET/POST (sem exposição direta em JSP) | codigoAlunoTurma | - | validacao_implicita | - | HTML/menuCurso/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.professorturma.Excluir` | GET principal (POST suportado) | codigoProfessorTurma | - | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.usuario.ListarProfessor | db_write;session_set |
| `Controller.fwk?_action=cadastro.professorturma.Gravar` | POST principal (GET suportado) | codigoModificacao;codigoProfessorTurma;professor;turma | - | Campo Turma Ã© obrigatÃ³rio | Turma jÃ¡ cadastrada para este Professor! | Campo Turma Ã© obrigatÃ³rio | Turma jÃ¡ cadastrada para este Professor! | Controller.fwk?_action=HTML/menuProfessorTurma/formulario.jsp | Controller.fwk?_action=cadastro.usuario.ListarProfessor | db_write;session_set |
| `Controller.fwk?_action=cadastro.professorturma.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuProfessorTurma/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.professorturma.Listar` | GET principal (POST suportado) | codigoUsuario;nome | - | validacao_implicita | - | HTML/menuProfessorTurma/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.relatorio.ConsultaRelatorio` | POST principal (GET suportado) | data;disciplina;modulo;turma | user | Data invÃ¡lida! | Data invÃ¡lida! | HTML/menuProfessor/listarRelatorio.jsp | session_set |
| `Controller.fwk?_action=cadastro.relatorio.ListarModulos` | GET principal (POST suportado) | - | - | validacao_implicita | - | HTML/menuProfessor/listarModulos.jsp | session_set |
| `Controller.fwk?_action=cadastro.turma.Alterar` | GET principal (POST suportado) | codigoTurma | - | validacao_implicita | - | HTML/menuTurma/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.turma.AtivarDesativar` | GET principal (POST suportado) | - | turmaDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.turma.Listar | db_write |
| `Controller.fwk?_action=cadastro.turma.Excluir` | GET/POST (misto) | - | turmaDTO | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.turma.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.turma.Gravar` | POST principal (GET suportado) | ativo;codigoModificacao;codigoTurma;siglaTurma;turma | - | Campo SIGLA Ã© obrigatÃ³rio | Campo TURMA Ã© obrigatÃ³rio | Turma jÃ¡ cadastrada! | Campo SIGLA Ã© obrigatÃ³rio | Campo TURMA Ã© obrigatÃ³rio | Turma jÃ¡ cadastrada! | Controller.fwk?_action=HTML/menuTurma/formulario.jsp | Controller.fwk?_action=cadastro.turma.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.turma.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuTurma/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.turma.Listar` | GET principal (POST suportado) | letra | - | validacao_implicita | - | HTML/menuTurma/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.turma.Selecionar` | GET principal (POST suportado) | codigoTurma | - | validacao_implicita | - | HTML/menuTurma/descricao.jsp | session_set |
| `Controller.fwk?_action=cadastro.usuario.Alterar` | GET principal (POST suportado) | codigoUsuario | - | validacao_implicita | - | HTML/menuUsuario/formularioAlterar.jsp | session_set |
| `Controller.fwk?_action=cadastro.usuario.AtivarDesativar` | GET principal (POST suportado) | - | usuarioDTO | validacao_implicita | - | Controller.fwk?_action=cadastro.usuario.Listar | db_write |
| `Controller.fwk?_action=cadastro.usuario.Excluir` | GET/POST (misto) | - | usuarioDTO | Chave estrangeira | Chave estrangeira | Controller.fwk?_action=cadastro.usuario.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.usuario.Gravar` | POST principal (GET suportado) | ativo;cod_usuario;codigoModificacao;confirmaSenha;matricula;nome;senha;tipoUsuario;usuario | - | Campo MATRICULA Ã© obrigatÃ³rio | Campo NOME deve conter mais de 2 caracteres | Campo NOME Ã© obrigatÃ³rio | Campo SENHA deve conter mais de 3 caracteres | Campo SENHA Ã© obrigatÃ³rio | Campo USUARIO deve conter mais de 3 caracteres | Campo USUARIO Ã© obrigatÃ³rio | O Campo CONFIRMA SENHA estÃ¡ diferente de SENHA | UsuÃ¡rio ou MatrÃ­cula jÃ¡ cadastrado! | Campo MATRICULA Ã© obrigatÃ³rio | Campo NOME deve conter mais de 2 caracteres | Campo NOME Ã© obrigatÃ³rio | Campo SENHA deve conter mais de 3 caracteres | Campo SENHA Ã© obrigatÃ³rio | Campo USUARIO deve conter mais de 3 caracteres | Campo USUARIO Ã© obrigatÃ³rio | O Campo CONFIRMA SENHA estÃ¡ diferente de SENHA | UsuÃ¡rio ou MatrÃ­cula jÃ¡ cadastrado! | Controller.fwk?_action=HTML/menuUsuario/formulario.jsp | Controller.fwk?_action=cadastro.usuario.Listar | db_write;session_set |
| `Controller.fwk?_action=cadastro.usuario.Inserir` | POST principal (GET suportado) | - | - | validacao_implicita | - | HTML/menuUsuario/formulario.jsp | session_set |
| `Controller.fwk?_action=cadastro.usuario.Listar` | GET principal (POST suportado) | letra | - | validacao_implicita | - | HTML/menuUsuario/listar.jsp | session_set |
| `Controller.fwk?_action=cadastro.usuario.ListarAluno` | GET principal (POST suportado) | letra | - | validacao_implicita | - | HTML/menuUsuario/listarAluno.jsp | session_set |
| `Controller.fwk?_action=cadastro.usuario.ListarProfessor` | GET principal (POST suportado) | letra | - | validacao_implicita | - | HTML/menuUsuario/listarProfessor.jsp | session_set |
| `Controller.fwk?_action=cadastro.usuario.Selecionar` | GET principal (POST suportado) | codigoUsuario | - | validacao_implicita | - | HTML/menuUsuario/descricao.jsp | session_set |
| `Controller.fwk?_action=login.Logoff` | GET/POST (misto) | - | - | validacao_implicita | - | Controller.fwk?_action=HTML/login/login.jsp | session_set;session_remove |
| `Controller.fwk?_action=login.ValidarLogin` | POST principal (GET suportado) | senha;usuario | - | Usuario ou Senha invÃ¡lidos | Usuario ou Senha invÃ¡lidos | Controller.fwk?_action=/HTML/login/login.jsp | Controller.fwk?_action=/HTML/menuAdministrador/administrador.jsp | Controller.fwk?_action=/HTML/menuAluno/aluno.jsp | Controller.fwk?_action=/HTML/menuProfessor/professor.jsp | session_set |
| `Controller.fwk?_action=pdf.DownloadAluno` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp | session_set;filesystem_io;binary_response |
| `Controller.fwk?_action=pdf.DownloadCurso` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp | session_set;filesystem_io;binary_response |
| `Controller.fwk?_action=pdf.DownloadDisciplina` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp | session_set;filesystem_io;binary_response |
| `Controller.fwk?_action=pdf.DownloadModulo` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp | session_set;filesystem_io;binary_response |
| `Controller.fwk?_action=pdf.DownloadProfessor` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp | session_set;filesystem_io;binary_response |
| `Controller.fwk?_action=pdf.DownloadTurma` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | Controller.fwk?_action=/HTML/menuAdministrador/relatorios.jsp | session_set;filesystem_io;binary_response |
| `Controller.fwk?_action=pdf.RelatorioAluno` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | - | session_set;filesystem_io |
| `Controller.fwk?_action=pdf.RelatorioCurso` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | - | session_set;filesystem_io |
| `Controller.fwk?_action=pdf.RelatorioDisciplina` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | - | session_set;filesystem_io |
| `Controller.fwk?_action=pdf.RelatorioModulo` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | - | session_set;filesystem_io |
| `Controller.fwk?_action=pdf.RelatorioProfessor` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | - | session_set;filesystem_io |
| `Controller.fwk?_action=pdf.RelatorioTurma` | GET/POST (sem exposição direta em JSP) | - | - | validacao_implicita | - | - | session_set;filesystem_io |

## Rotas JSP -> _action
- Total de rotas catalogadas: 334
- Fonte completa: `docs/migration/data/jsp_routes_catalog.csv`.

## Integridade de fluxo
- Referencias `_action` nao resolvidas como classe action: 1
- GAP: `cadastro.nota.Gravar`