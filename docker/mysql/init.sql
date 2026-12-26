SET NAMES utf8;

-- Servcodor: localhost

SET SQL_MODE="NO_AUTO_VALUE_ON_ZERO";

-- Banco de Dados: "SCONTROL"

-- --------------------------------------------------------

--
-- Estrutura da tabela `Usuarios`
--

DROP TABLE IF EXISTS `Usuarios`;
CREATE TABLE IF NOT EXISTS `Usuarios` (
  `cod_usuario` INT(20) NOT NULL AUTO_INCREMENT,
  `usuario` VARCHAR(30) NOT NULL,
  `senha` VARCHAR(30) NOT NULL,
  `nome` VARCHAR(80) NOT NULL,
  `matricula` VARCHAR(20) NOT NULL,
  `tipo` INT(20) NOT NULL,
  `ativo` CHAR NOT NULL,
PRIMARY KEY  (`cod_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Disciplinas`
--

DROP TABLE IF EXISTS `Disciplinas`;
CREATE TABLE IF NOT EXISTS `Disciplinas` (
  `cod_disciplina` INT(20) NOT NULL auto_increment,
  `disciplina` VARCHAR(50) NOT NULL,
  `sigla` VARCHAR(20) NOT NULL,
  `ativo` CHAR NOT NULL,
PRIMARY KEY  (`cod_disciplina`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Cursos`
--

DROP TABLE IF EXISTS `Cursos`;
CREATE TABLE IF NOT EXISTS `Cursos` (
  `cod_curso` INT(20) NOT NULL auto_increment,
  `curso` VARCHAR(50) NOT NULL,
  `duracao_curso` VARCHAR(30) NOT NULL,
  `modalidade_curso` VARCHAR(30) NOT NULL,
  `ativo` CHAR NOT NULL,
PRIMARY KEY  (`cod_curso`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Turmas`
--

DROP TABLE IF EXISTS `Turmas`;
CREATE TABLE IF NOT EXISTS `Turmas` (
  `cod_turma` INT(20) NOT NULL auto_increment,
  `turma` VARCHAR(50) NOT NULL,
  `sigla_turma` VARCHAR(30) NOT NULL,
  `ativo` CHAR NOT NULL,
PRIMARY KEY  (`cod_turma`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Modulos`
--

DROP TABLE IF EXISTS `Modulos`;
CREATE TABLE IF NOT EXISTS `Modulos` (
  `cod_modulo` INT(20) NOT NULL auto_increment,
  `modulo` VARCHAR(50) NOT NULL,
  `ativo` CHAR NOT NULL,
PRIMARY KEY  (`cod_modulo`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Chaves`
--

DROP TABLE IF EXISTS `Chaves`;
CREATE TABLE IF NOT EXISTS `Chaves` (
  `cod_chave` INT(20) NOT NULL auto_increment,
  `disciplina_fk` INT(20) NOT NULL,
  `modulo_fk` INT(20) NOT NULL,
  `turma_fk` INT(20) NOT NULL,
  `data` DATE NOT NULL,
PRIMARY KEY  (`cod_chave`),
FOREIGN KEY (`disciplina_fk`) REFERENCES `disciplinas`(`cod_disciplina`),
FOREIGN KEY (`modulo_fk`) REFERENCES `modulos`(`cod_modulo`),
FOREIGN KEY (`turma_fk`) REFERENCES `turmas`(`cod_turma`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Conteudos`
--

DROP TABLE IF EXISTS `Conteudos`;
CREATE TABLE IF NOT EXISTS `Conteudos` (
  `cod_conteudo` INT(20) NOT NULL auto_increment,
  `chave_fk` INT(20) NOT NULL,
  `usuario_fk` INT(20) NOT NULL,
  `conteudo` VARCHAR(255) NOT NULL,
  `observacao` VARCHAR(255) NOT NULL,
PRIMARY KEY  (`cod_conteudo`),
FOREIGN KEY (`chave_fk`) REFERENCES `chaves`(`cod_chave`),
FOREIGN KEY (`usuario_fk`) REFERENCES `usuarios`(`cod_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Presencas`
--

DROP TABLE IF EXISTS `Presencas`;
CREATE TABLE IF NOT EXISTS `Presencas` (
  `cod_presenca` INT(20) NOT NULL auto_increment,
  `chave_fk` INT(20) NOT NULL,
  `usuario_fk` INT(20) NOT NULL,
  `total_aula` INT(20) NOT NULL,
  `presenca` VARCHAR(20) NOT NULL,
PRIMARY KEY  (`cod_presenca`),
FOREIGN KEY (`chave_fk`) REFERENCES `chaves`(`cod_chave`),
FOREIGN KEY (`usuario_fk`) REFERENCES `usuarios`(`cod_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Notas`
--

DROP TABLE IF EXISTS `Notas`;
CREATE TABLE IF NOT EXISTS `Notas` (
  `cod_nota` INT(20) NOT NULL auto_increment,
  `curso_fk` INT(20) NOT NULL,
  `usuario_fk` INT(20) NOT NULL,
  `disciplina_fk` INT(20) NOT NULL,
  `turma_fk` INT(20) NOT NULL,
  `nota` VARCHAR(20) NOT NULL,
PRIMARY KEY  (`cod_nota`),
FOREIGN KEY (`curso_fk`) REFERENCES `cursos`(`cod_curso`),
FOREIGN KEY (`usuario_fk`) REFERENCES `usuarios`(`cod_usuario`),
FOREIGN KEY (`disciplina_fk`) REFERENCES `disciplinas`(`cod_disciplina`),
FOREIGN KEY (`turma_fk`) REFERENCES `turmas`(`cod_turma`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Alunos_Turmas`
--

DROP TABLE IF EXISTS `Alunos_Turmas`;
CREATE TABLE IF NOT EXISTS `Alunos_Turmas` (
  `cod_alunos_turmas` INT(20) NOT NULL auto_increment,
  `usuario_fk` INT(20) NOT NULL,
  `turma_fk` INT(20) NOT NULL,
PRIMARY KEY  (`cod_alunos_turmas`),
FOREIGN KEY (`usuario_fk`) REFERENCES `usuarios`(`cod_usuario`),
FOREIGN KEY (`turma_fk`) REFERENCES `turmas`(`cod_turma`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;

--
-- Estrutura da tabela `Professores_Turmas`
--

DROP TABLE IF EXISTS `Professores_Turmas`;
CREATE TABLE IF NOT EXISTS `Professores_Turmas` (
  `cod_professores_turmas` INT(20) NOT NULL auto_increment,
  `usuario_fk` INT(20) NOT NULL,
  `turma_fk` INT(20) NOT NULL,
PRIMARY KEY  (`cod_professores_turmas`),
FOREIGN KEY (`usuario_fk`) REFERENCES `usuarios`(`cod_usuario`),
FOREIGN KEY (`turma_fk`) REFERENCES `turmas`(`cod_turma`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;


--
-- Estrutura da tabela `Cursos_Disciplinas`
--

DROP TABLE IF EXISTS `Cursos_Disciplinas`;
CREATE TABLE IF NOT EXISTS `Cursos_Disciplinas` (
  `cod_cursos_disciplinas` INT(20) NOT NULL auto_increment,
  `curso_fk` INT(20) NOT NULL,
  `disciplina_fk` INT(20) NOT NULL,
PRIMARY KEY  (`cod_cursos_disciplinas`),
FOREIGN KEY (`curso_fk`) REFERENCES `cursos`(`cod_curso`),
FOREIGN KEY (`disciplina_fk`) REFERENCES `disciplinas`(`cod_disciplina`)
) ENGINE=InnoDB DEFAULT CHARSET=latin1;



--
-- Insert Administrador
--

INSERT INTO `Usuarios` (
`cod_usuario`, `usuario`, `senha`, `nome`, `matricula`, `tipo`, `ativo`)
VALUES
('1', 'admin', 'admin', 'Administrador', '0000', '1', '1'),
('2', 'professor', 'professor', 'Professor', '0001', '2', '1'),
('3', 'danilo', 'danilo', 'Danilo de Carvalho Silva', '0002', '2', '1'),
('4', 'aluno', 'aluno', 'Aluno', '0003', '3', '1'),
('5', 'lore', 'lore', 'Lore Heinz', '0004', '3', '1');


--
-- Insert Cursos
--

INSERT INTO `Cursos` (
`cod_curso`, `curso`, `duracao_curso`, `modalidade_curso`, `ativo`)
VALUES
('1', 'Análise de Sistemas', '5 Semestres', 'Graduação', '1'),
('2', 'Redes de Computadores', '5 Semestres', 'Graduação', '1'),
('3', 'Sistemas para Internet', '5 Semestres', 'Graduação', '1')
;

