-- INSERIR CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_inserir_cursos` $$
CREATE PROCEDURE `csp_inserir_cursos`(IN nome_curso VARCHAR(50), IN duracao_curso VARCHAR(30), IN modalidade_curso VARCHAR(30), IN ativo_curso CHAR)
BEGIN
INSERT INTO Cursos (curso, duracao_curso, modalidade_curso, ativo)
VALUES(nome_curso, duracao_curso, modalidade_curso, ativo_curso);
END $$
DELIMITER;

-- LISTAR CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_listar_cursos` $$
CREATE PROCEDURE `csp_listar_cursos`()
BEGIN
SELECT cod_curso, curso, duracao_curso, modalidade_curso, ativo FROM Cursos ORDER BY curso;
END $$
DELIMITER;

-- EXCLUIR CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_excluir_cursos` $$
CREATE PROCEDURE `csp_excluir_cursos`(IN codigo_curso INT(11))
BEGIN
DELETE FROM Cursos WHERE cod_curso = codigo_curso;
END $$
DELIMITER;

-- ATUALIZAR CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_atualizar_cursos` $$
CREATE PROCEDURE `csp_atualizar_cursos`(IN nome_curso VARCHAR(50), IN duracao VARCHAR(30), IN modalidade VARCHAR(30), IN ativo_curso CHAR, IN codigo_curso INT(20))
BEGIN
UPDATE Cursos SET Curso=nome_curso, duracao_curso=duracao, modalidade_curso=modalidade, ativo=ativo_curso WHERE cod_curso=codigo_curso;
END $$
DELIMITER;

-- VERIFICAR CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_verificar_cursos` $$
CREATE PROCEDURE `csp_verificar_cursos`(IN nome_curso VARCHAR(20))
BEGIN
SELECT cod_curso, curso, ativo FROM Cursos WHERE curso=nome_curso;
END $$
DELIMITER;

-- SELECIONAR CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_selecionar_cursos` $$
CREATE PROCEDURE `csp_selecionar_cursos`(IN codigo_curso INT(11))
BEGIN
SELECT cod_curso, curso, duracao_curso, modalidade_curso, ativo FROM Cursos WHERE cod_curso=codigo_curso;
END $$
DELIMITER;

-- ÚLTIMO CURSOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `csp_ultimo_cursos` $$
CREATE PROCEDURE `csp_ultimo_cursos`()
BEGIN
SELECT last_insert_id() AS ultimo;
END $$
DELIMITER;

-- INSERIR MÓDULOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `msp_inserir_modulos` $$
CREATE PROCEDURE `msp_inserir_modulos`(IN nome_modulo VARCHAR(20), IN ativo_modulo CHAR)
BEGIN
INSERT INTO Modulos (modulo, ativo)
VALUES(nome_modulo, ativo_modulo);
END $$
DELIMITER;

-- LISTAR MÓDULOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `msp_listar_modulos` $$
CREATE PROCEDURE `msp_listar_modulos`()
BEGIN
SELECT cod_modulo, modulo, ativo FROM Modulos ORDER BY modulo;
END $$
DELIMITER;

-- EXCLUIR MÓDULOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `msp_excluir_modulos` $$
CREATE PROCEDURE `msp_excluir_modulos`(IN codigo_modulo INT(11))
BEGIN
DELETE FROM Modulos WHERE cod_modulo = codigo_modulo;
END $$
DELIMITER;

-- ATUALIZAR MÓDULOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `msp_atualizar_modulos` $$
CREATE PROCEDURE `msp_atualizar_modulos`(IN nome_modulo VARCHAR(20), IN ativo_modulo CHAR, IN codigo_modulo INT(11))
BEGIN
UPDATE Modulos SET Modulo=nome_modulo, ativo=ativo_modulo WHERE cod_modulo=codigo_modulo;
END $$
DELIMITER;

-- VERIFICAR MÓDULOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `msp_verificar_modulos` $$
CREATE PROCEDURE `msp_verificar_modulos`(IN nome_modulo VARCHAR(20))
BEGIN
SELECT cod_modulo, modulo, ativo FROM Modulos WHERE modulo=nome_modulo;
END $$
DELIMITER;

-- SELECIONAR MÓDULOS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `msp_selecionar_modulos` $$
CREATE PROCEDURE `msp_selecionar_modulos`(IN codigo_modulo INT(11))
BEGIN
SELECT cod_modulo, modulo, ativo FROM Modulos WHERE cod_modulo=codigo_modulo;
END $$
DELIMITER;

-- INSERIR TURMAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `tsp_inserir_turmas` $$
CREATE PROCEDURE `tsp_inserir_turmas`(IN nome_turma VARCHAR(20), IN sigla_turma VARCHAR(10), IN ativo_turma CHAR)
BEGIN
INSERT INTO turmas (turma, sigla_turma, ativo)
VALUES(nome_turma, sigla_turma, ativo_turma);
END $$
DELIMITER;

-- LISTAR TURMAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `tsp_listar_turmas` $$
CREATE PROCEDURE `tsp_listar_turmas`()
BEGIN
SELECT cod_turma, turma, sigla_turma, ativo FROM Turmas ORDER BY turma;
END $$
DELIMITER;

-- EXCLUIR TURMAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `tsp_excluir_turmas` $$
CREATE PROCEDURE `tsp_excluir_turmas`(IN codigo_turma INT(11))
BEGIN
DELETE FROM Turmas WHERE cod_turma = codigo_turma;
END $$
DELIMITER;

-- ATUALIZAR TURMAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `tsp_atualizar_turmas` $$
CREATE PROCEDURE `tsp_atualizar_turmas`(IN nome_turma VARCHAR(20), IN sigla_turma VARCHAR(10), IN ativo_turma CHAR, IN codigo_turma INT(11))
BEGIN
UPDATE Turmas SET Turma=nome_turma, sigla_turma=sigla_turma, ativo=ativo_turma WHERE cod_turma=codigo_turma;
END $$
DELIMITER;

-- VERIFICAR TURMAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `tsp_verificar_turmas` $$
CREATE PROCEDURE `tsp_verificar_turmas`(IN nome_turma VARCHAR(20))
BEGIN
SELECT cod_turma, turma, sigla_turma, ativo FROM Turmas WHERE turma=nome_turma;
END $$
DELIMITER;

-- SELECIONAR TURMAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `tsp_selecionar_turmas` $$
CREATE PROCEDURE `tsp_selecionar_turmas`(IN codigo_turma INT(11))
BEGIN
SELECT cod_turma, turma, sigla_turma, ativo FROM Turmas WHERE cod_turma=codigo_turma;
END $$
DELIMITER;

-- INSERIR PROFESSOR/TURMA --
DELIMITER $$
DROP PROCEDURE IF EXISTS `psp_inserir_professorturma` $$
CREATE PROCEDURE `psp_inserir_professorturma`(IN usuario_fk int(11), IN turma_fk int(11))
BEGIN
INSERT INTO professores_turmas (usuario_fk, turma_fk)
VALUES(usuario_fk, turma_fk);
END $$
DELIMITER;

-- INSERIR CHAVE --
DELIMITER $$
DROP PROCEDURE IF EXISTS `chsp_inserir_chaves` $$
CREATE PROCEDURE `chsp_inserir_chaves`(IN disciplina_fk int(11), IN modulo_fk int(11), IN turma_fk int(11),
data_chave date)
BEGIN
INSERT INTO chaves (disciplina_fk, modulo_fk, tuma_fk, data)
VALUES(disciplina_fk, modulo_fk, turma_fk, data_chave);
END $$
DELIMITER;

-- INSERIR DISCIPLINAS
DELIMITER $$
DROP PROCEDURE IF EXISTS `dsp_inserir_disciplinas` $$
CREATE PROCEDURE `dsp_inserir_disciplinas`(IN nome_disciplina varchar(20), IN sigla_disciplina varchar(10), IN ativo_disciplina char)
BEGIN
INSERT INTO Disciplinas (disciplina, sigla, ativo)
VALUES(nome_disciplina, sigla_disciplina, ativo_disciplina);
END $$
DELIMITER;


-- LISTAR DISCIPLINAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `dsp_listar_disciplinas` $$
CREATE PROCEDURE `dsp_listar_disciplinas`()
BEGIN
SELECT cod_disciplina, disciplina, sigla, ativo FROM Disciplinas ORDER BY disciplina;
END $$
DELIMITER;

-- EXCLUIR DISCIPLINAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `dsp_excluir_disciplinas` $$
CREATE PROCEDURE `dsp_excluir_disciplinas`(IN codigo_disciplina INT(11))
BEGIN
DELETE FROM Disciplinas WHERE cod_disciplina = codigo_disciplina;
END $$
DELIMITER;

-- ATUALIZAR DISCIPLINAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `dsp_atualizar_disciplinas` $$
CREATE PROCEDURE `dsp_atualizar_disciplinas`(IN nome_disciplina VARCHAR(20), IN sigla_disciplina VARCHAR(10), IN ativo_disciplina CHAR, IN codigo_disciplina INT(11))
BEGIN
UPDATE Disciplinas SET Disciplina=nome_disciplina, sigla=sigla_disciplina, ativo=ativo_disciplina WHERE cod_disciplina=codigo_disciplina;
END $$
DELIMITER;

-- VERIFICAR DISCIPLINAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `dsp_verificar_disciplinas` $$
CREATE PROCEDURE `dsp_verificar_disciplinas`(IN nome_disciplina VARCHAR(20))
BEGIN
SELECT cod_disciplina, disciplina, sigla, ativo FROM Disciplinas WHERE disciplina=nome_disciplina;
END $$
DELIMITER;

-- SELECIONAR DISCIPLINAS --
DELIMITER $$
DROP PROCEDURE IF EXISTS `dsp_selecionar_disciplinas` $$
CREATE PROCEDURE `dsp_selecionar_disciplinas`(IN codigo_disciplina INT(11))
BEGIN
SELECT cod_disciplina, disciplina, sigla, ativo FROM Disciplinas WHERE cod_disciplina=codigo_disciplina;
END $$
DELIMITER;

-- INSERIR USUÁRIOS
DELIMITER $$
DROP PROCEDURE IF EXISTS `usp_inserir_usuarios` $$
CREATE PROCEDURE `usp_inserir_usuarios`(IN usuario_usuario varchar(20), IN senha_usuario varchar(20),
IN nome_usuario varchar(50), IN matricula_usuario varchar(10), IN tipo_usuario int(11), ativo_usuario char)
BEGIN
INSERT INTO Usuarios (usuario, senha, nome, matricula, tipo, ativo)
VALUES(usuario_usuario, senha_usuario, nome_usuario, matricula_usuario, tipo_usuario, ativo_usuario);
END $$
DELIMITER;

-- INSERIR ALUNO/TURMAS
DELIMITER $$
DROP PROCEDURE IF EXISTS `asp_inserir_alunos_turmas` $$
CREATE PROCEDURE `asp_inserir_alunos_turmas`(IN usuario_fk int(11), IN turma_fk int(11))
BEGIN
INSERT INTO Alunos_Turmas (usuario_fk, turma_fk)
VALUES(usuario_fk, turma_fk);
END $$
DELIMITER;

-- EXCLUIR ALUNO/TURMAS
DELIMITER $$
DROP PROCEDURE IF EXISTS `asp_excluir_alunos_turmas` $$
CREATE PROCEDURE `asp_excluir_alunos_turmas`(IN codigo_alunos_turmas INT(11))
BEGIN
DELETE FROM Alunos_turmas WHERE cod_alunos_turmas = codigo_alunos_turmas;
END $$
DELIMITER;

-- INSERIR CONTEÚDO
DELIMITER $$
DROP PROCEDURE IF EXISTS `cosp_inserir_conteudos` $$
CREATE PROCEDURE `cosp_inserir_conteudos`(IN chave_fk int(11), IN usuario_fk int(11), conteudo_conteudo varchar(20),
conteudo_observacao varchar (20))
BEGIN
INSERT INTO Conteudos (chave_fk, usuario_fk, conteudo, observacao)
VALUES(chave_fk, usuario_fk, conteudo_conteudo, conteudo_observacao);
END $$
DELIMITER;