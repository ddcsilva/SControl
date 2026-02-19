# Modelo de Dados Inferido

Inferencia baseada em `script.sql` e SQL efetivamente observado nos DAOs.

## Entidades

### Alunos_Turmas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `cod_alunos_turmas` | INT(20) | yes | - | no | - | - |
| `turma_fk` | INT(20) | no | turmas.cod_turma | no | - | - |
| `usuario_fk` | INT(20) | no | usuarios.cod_usuario | no | - | - |

### Chaves

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `cod_chave` | INT(20) | yes | - | no | - | - |
| `data` | DATE | no | - | no | - | - |
| `disciplina_fk` | INT(20) | no | disciplinas.cod_disciplina | no | - | - |
| `modulo_fk` | INT(20) | no | modulos.cod_modulo | no | - | - |
| `turma_fk` | INT(20) | no | turmas.cod_turma | no | - | - |

### Conteudos

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `chave_fk` | INT(20) | no | chaves.cod_chave | no | - | - |
| `cod_conteudo` | INT(20) | yes | - | no | - | - |
| `conteudo` | VARCHAR(255) | no | - | no | - | - |
| `observacao` | VARCHAR(255) | no | - | no | - | - |
| `usuario_fk` | INT(20) | no | usuarios.cod_usuario | no | - | - |

### Cursos

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `ativo` | CHAR | no | - | no | - | Flag lógico de ativação |
| `cod_curso` | INT(20) | yes | - | no | - | - |
| `curso` | VARCHAR(50) | no | - | no | - | - |
| `duracao_curso` | VARCHAR(30) | no | - | no | - | - |
| `modalidade_curso` | VARCHAR(30) | no | - | no | - | - |

### Cursos_Disciplinas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `cod_cursos_disciplinas` | INT(20) | yes | - | no | - | - |
| `curso_fk` | INT(20) | no | cursos.cod_curso | no | - | - |
| `disciplina_fk` | INT(20) | no | disciplinas.cod_disciplina | no | - | - |

### Disciplinas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `ativo` | CHAR | no | - | no | - | Flag lógico de ativação |
| `cod_disciplina` | INT(20) | yes | - | no | - | - |
| `disciplina` | VARCHAR(50) | no | - | no | - | - |
| `sigla` | VARCHAR(20) | no | - | no | - | - |

### Modulos

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `ativo` | CHAR | no | - | no | - | Flag lógico de ativação |
| `cod_modulo` | INT(20) | yes | - | no | - | - |
| `modulo` | VARCHAR(50) | no | - | no | - | - |

### Notas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `cod_nota` | INT(20) | yes | - | no | - | - |
| `curso_fk` | INT(20) | no | cursos.cod_curso | no | - | - |
| `disciplina_fk` | INT(20) | no | disciplinas.cod_disciplina | no | - | - |
| `nota` | VARCHAR(20) | no | - | no | - | - |
| `turma_fk` | INT(20) | no | turmas.cod_turma | no | - | - |
| `usuario_fk` | INT(20) | no | usuarios.cod_usuario | no | - | - |

### Presencas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `chave_fk` | INT(20) | no | chaves.cod_chave | no | - | - |
| `cod_presenca` | INT(20) | yes | - | no | - | - |
| `presenca` | VARCHAR(20) | no | - | no | - | - |
| `total_aula` | INT(20) | no | - | no | - | - |
| `usuario_fk` | INT(20) | no | usuarios.cod_usuario | no | - | - |

### Professores_Turmas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `cod_professores_turmas` | INT(20) | yes | - | no | - | - |
| `turma_fk` | INT(20) | no | turmas.cod_turma | no | - | - |
| `usuario_fk` | INT(20) | no | usuarios.cod_usuario | no | - | - |

### Turmas

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `ativo` | CHAR | no | - | no | - | Flag lógico de ativação |
| `cod_turma` | INT(20) | yes | - | no | - | - |
| `sigla_turma` | VARCHAR(30) | no | - | no | - | - |
| `turma` | VARCHAR(50) | no | - | no | - | - |

### Usuarios

| Coluna | Tipo | PK | FK | Nulo | Default | Observacoes |
|---|---|---|---|---|---|---|
| `ativo` | CHAR | no | - | no | - | Flag lógico de ativação |
| `cod_usuario` | INT(20) | yes | - | no | - | - |
| `matricula` | VARCHAR(20) | no | - | no | - | - |
| `nome` | VARCHAR(80) | no | - | no | - | - |
| `senha` | VARCHAR(30) | no | - | no | - | - |
| `tipo` | INT(20) | no | - | no | - | - |
| `usuario` | VARCHAR(30) | no | - | no | - | - |

## Relacionamentos FK
- `Alunos_Turmas.turma_fk` -> `turmas.cod_turma`
- `Alunos_Turmas.usuario_fk` -> `usuarios.cod_usuario`
- `Chaves.disciplina_fk` -> `disciplinas.cod_disciplina`
- `Chaves.modulo_fk` -> `modulos.cod_modulo`
- `Chaves.turma_fk` -> `turmas.cod_turma`
- `Conteudos.chave_fk` -> `chaves.cod_chave`
- `Conteudos.usuario_fk` -> `usuarios.cod_usuario`
- `Cursos_Disciplinas.curso_fk` -> `cursos.cod_curso`
- `Cursos_Disciplinas.disciplina_fk` -> `disciplinas.cod_disciplina`
- `Notas.curso_fk` -> `cursos.cod_curso`
- `Notas.disciplina_fk` -> `disciplinas.cod_disciplina`
- `Notas.turma_fk` -> `turmas.cod_turma`
- `Notas.usuario_fk` -> `usuarios.cod_usuario`
- `Presencas.chave_fk` -> `chaves.cod_chave`
- `Presencas.usuario_fk` -> `usuarios.cod_usuario`
- `Professores_Turmas.turma_fk` -> `turmas.cod_turma`
- `Professores_Turmas.usuario_fk` -> `usuarios.cod_usuario`

## Regras implicitas
- `Usuarios.tipo`: 1=Administrador, 2=Professor, 3=Aluno.
- Flags `ativo` implementam desativacao logica em cadastros.
- `Notas.nota` armazenada como `VARCHAR(20)` apesar de semantica numerica.
- Tabelas de associacao sem unicidade composta declarada no DDL.

## Divergencias codigo x SQL
- `ChaveDAO.atualizar` nao popula parametro `data` no SQL de update.
- Consultas DAO com concatenacao dinamica de filtros e parametros.
- `storedProcedure.sql` com inconsistencias e sem uso direto observado.
- DDL legado com sintaxe antiga `TYPE=INNODB`.