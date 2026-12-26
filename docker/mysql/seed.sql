SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

TRUNCATE TABLE `Presencas`;
TRUNCATE TABLE `Conteudos`;
TRUNCATE TABLE `Notas`;
TRUNCATE TABLE `Chaves`;
TRUNCATE TABLE `Alunos_Turmas`;
TRUNCATE TABLE `Professores_Turmas`;
TRUNCATE TABLE `Cursos_Disciplinas`;
TRUNCATE TABLE `Modulos`;
TRUNCATE TABLE `Turmas`;
TRUNCATE TABLE `Disciplinas`;
TRUNCATE TABLE `Cursos`;
TRUNCATE TABLE `Usuarios`;

-- --------------------------------------------------------
-- Usuarios (16 registros: 2 admins, 4 professores, 10 alunos)
-- --------------------------------------------------------
INSERT INTO `Usuarios` (`cod_usuario`, `usuario`, `senha`, `nome`, `matricula`, `tipo`, `ativo`) VALUES
(1, 'admin', 'admin', 'Administrador', '0000', 1, '1'),
(2, 'professor', 'professor', 'Professor', '0001', 2, '1'),
(3, 'danilo', 'danilo', 'Danilo de Carvalho Silva', '0002', 2, '1'),
(4, 'aluno', 'aluno', 'Aluno', '0003', 3, '1'),
(5, 'lore', 'lore', 'Lore Heinz', '0004', 3, '1'),
(6, 'secretaria', 'secretaria', 'Secretaria Acadêmica', '0005', 1, '1'),
(7, 'pedro', 'pedro', 'Pedro Quina', '0006', 2, '1'),
(8, 'marcelo', 'marcelo', 'Marcelo Fernandes', '0007', 2, '1'),
(9, 'ana.souza', '1234', 'Ana Paula Souza', '20100101', 3, '1'),
(10, 'bruno.lima', '1234', 'Bruno Henrique Lima', '20100102', 3, '1'),
(11, 'camila.rocha', '1234', 'Camila Ferreira Rocha', '20100103', 3, '1'),
(12, 'diego.martins', '1234', 'Diego Oliveira Martins', '20100104', 3, '1'),
(13, 'eduarda.costa', '1234', 'Eduarda Ribeiro Costa', '20100105', 3, '1'),
(14, 'felipe.santos', '1234', 'Felipe Almeida Santos', '20100106', 3, '1'),
(15, 'gabriela.mendes', '1234', 'Gabriela Nunes Mendes', '20100107', 3, '1'),
(16, 'henrique.dias', '1234', 'Henrique Barbosa Dias', '20100108', 3, '1');

-- --------------------------------------------------------
-- Cursos (4 registros)
-- --------------------------------------------------------
INSERT INTO `Cursos` (`cod_curso`, `curso`, `duracao_curso`, `modalidade_curso`, `ativo`) VALUES
(1, 'Análise de Sistemas', '5 Semestres', 'Graduação', '1'),
(2, 'Redes de Computadores', '5 Semestres', 'Graduação', '1'),
(3, 'Sistemas para Internet', '5 Semestres', 'Graduação', '1'),
(4, 'Técnico em Informática', '3 Semestres', 'Técnico', '1');

-- --------------------------------------------------------
-- Disciplinas (8 registros)
-- --------------------------------------------------------
INSERT INTO `Disciplinas` (`cod_disciplina`, `disciplina`, `sigla`, `ativo`) VALUES
(1, 'Programação Orientada a Objetos', 'POO', '1'),
(2, 'Banco de Dados I', 'BD1', '1'),
(3, 'Desenvolvimento Web com Java', 'DWJ', '1'),
(4, 'Engenharia de Software', 'ESW', '1'),
(5, 'Redes de Computadores I', 'RDC1', '1'),
(6, 'Sistemas Operacionais', 'SOP', '1'),
(7, 'Algoritmos e Estrutura de Dados', 'AED', '1'),
(8, 'Segurança da Informação', 'SEG', '1');

-- --------------------------------------------------------
-- Cursos_Disciplinas (16 vínculos)
-- --------------------------------------------------------
INSERT INTO `Cursos_Disciplinas` (`cod_cursos_disciplinas`, `curso_fk`, `disciplina_fk`) VALUES
-- Curso 1: Análise de Sistemas -> 1,2,3,4,7
(1, 1, 1),
(2, 1, 2),
(3, 1, 3),
(4, 1, 4),
(5, 1, 7),
-- Curso 2: Redes de Computadores -> 5,6,8,2
(6, 2, 5),
(7, 2, 6),
(8, 2, 8),
(9, 2, 2),
-- Curso 3: Sistemas para Internet -> 3,2,1,4
(10, 3, 3),
(11, 3, 2),
(12, 3, 1),
(13, 3, 4),
-- Curso 4: Técnico em Informática -> 7,6,5
(14, 4, 7),
(15, 4, 6),
(16, 4, 5);

-- --------------------------------------------------------
-- Turmas (4 registros)
-- --------------------------------------------------------
INSERT INTO `Turmas` (`cod_turma`, `turma`, `sigla_turma`, `ativo`) VALUES
(1, 'Análise de Sistemas - Manhã', 'ADS-1M', '1'),
(2, 'Análise de Sistemas - Noite', 'ADS-2N', '1'),
(3, 'Redes de Computadores - Noite', 'RED-1N', '1'),
(4, 'Sistemas para Internet - Noite', 'SPI-1N', '1');

-- --------------------------------------------------------
-- Modulos (5 períodos)
-- --------------------------------------------------------
INSERT INTO `Modulos` (`cod_modulo`, `modulo`, `ativo`) VALUES
(1, '1º Período', '1'),
(2, '2º Período', '1'),
(3, '3º Período', '1'),
(4, '4º Período', '1'),
(5, '5º Período', '1');

-- --------------------------------------------------------
-- Professores_Turmas (11 vínculos)
-- --------------------------------------------------------
INSERT INTO `Professores_Turmas` (`cod_professores_turmas`, `usuario_fk`, `turma_fk`) VALUES
-- professor (2) -> Turmas 1, 2, 3, 4
(1, 2, 1),
(2, 2, 2),
(3, 2, 3),
(4, 2, 4),
-- danilo (3) -> Turmas 1, 2, 4
(5, 3, 1),
(6, 3, 2),
(7, 3, 4),
-- pedro (7) -> Turmas 1, 2
(8, 7, 1),
(9, 7, 2),
-- marcelo (8) -> Turmas 3, 4
(10, 8, 3),
(11, 8, 4);

-- --------------------------------------------------------
-- Alunos_Turmas (14 vínculos)
-- --------------------------------------------------------
INSERT INTO `Alunos_Turmas` (`cod_alunos_turmas`, `usuario_fk`, `turma_fk`) VALUES
-- Turma 1: aluno (4), lore (5), ana.souza (9), bruno.lima (10), camila.rocha (11)
(1, 4, 1),
(2, 5, 1),
(3, 9, 1),
(4, 10, 1),
(5, 11, 1),
-- Turma 2: diego.martins (12), eduarda.costa (13), felipe.santos (14)
(6, 12, 2),
(7, 13, 2),
(8, 14, 2),
-- Turma 3: gabriela.mendes (15), henrique.dias (16), aluno (4)
(9, 15, 3),
(10, 16, 3),
(11, 4, 3),
-- Turma 4: lore (5), ana.souza (9), camila.rocha (11)
(12, 5, 4),
(13, 9, 4),
(14, 11, 4);

-- --------------------------------------------------------
-- Chaves (8 aulas registradas em março de 2010)
-- --------------------------------------------------------
INSERT INTO `Chaves` (`cod_chave`, `disciplina_fk`, `modulo_fk`, `turma_fk`, `data`) VALUES
(1, 1, 1, 1, '2010-03-08'),
(2, 1, 1, 1, '2010-03-15'),
(3, 2, 1, 1, '2010-03-09'),
(4, 3, 1, 1, '2010-03-11'),
(5, 4, 1, 1, '2010-03-16'),
(6, 1, 2, 2, '2010-03-10'),
(7, 5, 1, 3, '2010-03-12'),
(8, 3, 1, 4, '2010-03-18');

-- --------------------------------------------------------
-- Conteudos (8 registros, 1 por chave)
-- --------------------------------------------------------
INSERT INTO `Conteudos` (`cod_conteudo`, `chave_fk`, `usuario_fk`, `conteudo`, `observacao`) VALUES
(1, 1, 2, 'Introdução a classes, objetos, encapsulamento e construtores em Java.', 'Exercícios práticos realizados no laboratório 2.'),
(2, 2, 3, 'Herança, polimorfismo e interfaces aplicadas a um sistema acadêmico.', 'Turma concluiu a lista de exercícios com bom aproveitamento.'),
(3, 3, 2, 'Modelagem entidade-relacionamento e normalização até a 3FN.', 'Revisar chaves estrangeiras para a próxima avaliação.'),
(4, 4, 3, 'Arquitetura MVC com Servlets, JSP e padrão Front Controller.', 'Exemplo prático baseado no projeto SControl.'),
(5, 5, 2, 'Levantamento de requisitos, casos de uso e diagramas UML.', 'Grupos apresentaram o escopo inicial do TCC.'),
(6, 6, 3, 'Coleções Java (List, Set, Map) e tratamento de exceções.', 'Aula expositiva com demonstração em código.'),
(7, 7, 2, 'Modelo OSI, arquitetura TCP/IP e endereçamento IPv4.', 'Prática de sub-redes prevista para a próxima aula.'),
(8, 8, 3, 'Taglibs JSTL, Expression Language (EL) e integração com MySQL via JDBC.', 'Configuração de ambiente Tomcat e MySQL validada.');

-- --------------------------------------------------------
-- Presencas (presenca = aulas assistidas em total_aula=4)
-- --------------------------------------------------------
INSERT INTO `Presencas` (`cod_presenca`, `chave_fk`, `usuario_fk`, `total_aula`, `presenca`) VALUES
-- Chave 1 (Turma 1, POO, 2010-03-08)
(1, 1, 4, 4, '4'),
(2, 1, 5, 4, '4'),
(3, 1, 9, 4, '3'),
(4, 1, 10, 4, '4'),
(5, 1, 11, 4, '2'),
-- Chave 2 (Turma 1, POO, 2010-03-15)
(6, 2, 4, 4, '3'),
(7, 2, 5, 4, '4'),
(8, 2, 9, 4, '4'),
(9, 2, 10, 4, '2'),
(10, 2, 11, 4, '4'),
-- Chave 3 (Turma 1, BD1, 2010-03-09)
(11, 3, 4, 4, '4'),
(12, 3, 5, 4, '3'),
(13, 3, 9, 4, '4'),
(14, 3, 10, 4, '4'),
(15, 3, 11, 4, '3'),
-- Chave 4 (Turma 1, DWJ, 2010-03-11)
(16, 4, 4, 4, '2'),
(17, 4, 5, 4, '4'),
(18, 4, 9, 4, '4'),
(19, 4, 10, 4, '3'),
(20, 4, 11, 4, '4'),
-- Chave 5 (Turma 1, ESW, 2010-03-16)
(21, 5, 4, 4, '4'),
(22, 5, 5, 4, '4'),
(23, 5, 9, 4, '2'),
(24, 5, 10, 4, '4'),
(25, 5, 11, 4, '4'),
-- Chave 6 (Turma 2, POO, 2010-03-10)
(26, 6, 12, 4, '4'),
(27, 6, 13, 4, '3'),
(28, 6, 14, 4, '4'),
-- Chave 7 (Turma 3, RDC1, 2010-03-12)
(29, 7, 15, 4, '4'),
(30, 7, 16, 4, '2'),
(31, 7, 4, 4, '3'),
-- Chave 8 (Turma 4, DWJ, 2010-03-18)
(32, 8, 5, 4, '4'),
(33, 8, 9, 4, '4'),
(34, 8, 11, 4, '3');

-- --------------------------------------------------------
-- Notas (valores de 1 a 2 caracteres: maxlength="2" no JSP)
-- --------------------------------------------------------
INSERT INTO `Notas` (`cod_nota`, `curso_fk`, `usuario_fk`, `disciplina_fk`, `turma_fk`, `nota`) VALUES
-- Turma 1, Curso 1 (ADS), POO (1)
(1, 1, 4, 1, 1, '9'),
(2, 1, 5, 1, 1, '10'),
(3, 1, 9, 1, 1, '8'),
(4, 1, 10, 1, 1, '7'),
(5, 1, 11, 1, 1, '8'),
-- Turma 1, Curso 1 (ADS), BD1 (2)
(6, 1, 4, 2, 1, '8'),
(7, 1, 5, 2, 1, '9'),
(8, 1, 9, 2, 1, '9'),
(9, 1, 10, 2, 1, '6'),
(10, 1, 11, 2, 1, '7'),
-- Turma 1, Curso 1 (ADS), DWJ (3)
(11, 1, 4, 3, 1, '10'),
(12, 1, 5, 3, 1, '10'),
(13, 1, 9, 3, 1, '8'),
(14, 1, 10, 3, 1, '8'),
(15, 1, 11, 3, 1, '9'),
-- Turma 1, Curso 1 (ADS), ESW (4)
(16, 1, 4, 4, 1, '8'),
(17, 1, 5, 4, 1, '9'),
(18, 1, 9, 4, 1, '7'),
(19, 1, 10, 4, 1, '8'),
(20, 1, 11, 4, 1, '9'),
-- Turma 2, Curso 1 (ADS), POO (1)
(21, 1, 12, 1, 2, '7'),
(22, 1, 13, 1, 2, '9'),
(23, 1, 14, 1, 2, '8'),
-- Turma 3, Curso 2 (Redes), RDC1 (5)
(24, 2, 15, 5, 3, '9'),
(25, 2, 16, 5, 3, '6'),
(26, 2, 4, 5, 3, '8'),
-- Turma 4, Curso 3 (SPI), DWJ (3)
(27, 3, 5, 3, 4, '10'),
(28, 3, 9, 3, 4, '9'),
(29, 3, 11, 3, 4, '8');

SET FOREIGN_KEY_CHECKS = 1;
