# Checklist de Migracao (Baseline Spring Boot Modular)

## Modelo de priorizacao
- `RiskScore = Impacto(1-5) * Probabilidade(1-5) * Acoplamento(1-3)`
- `QuickWinScore = Valor(1-5) + ReducaoRisco(1-5) - Esforco(1-5)`
- Prioridade: `P0`, `P1`, `P2`

## Matriz de risco e quick wins
| Trilha | Risco | RiskScore | Prioridade | QuickWinScore | Recomendacao |
|---|---|---:|---|---:|---|
| Seguranca | SQL dinamico concatenado | 75 | P0 | 6 | Parametrizar consultas e remover createStatement dinamico |
| Dados | JDBC hardcoded e credenciais fracas | 75 | P0 | 8 | Externalizar config/secrets |
| Seguranca | Sem RBAC server-side por action | 60 | P0 | 7 | Introduzir autorizacao centralizada |
| Confiabilidade | Recursos JDBC sem fechamento sistematico | 48 | P0 | 6 | Pool + try-with-resources |
| Arquitetura | Acoplamento JSP/Action/Sessao | 48 | P1 | 4 | Separar casos de uso e API |
| Plataforma | Dependencias legadas obsoletas | 48 | P1 | 5 | Atualizacao progressiva da stack |
| Qualidade | Testes efetivos inexistentes | 60 | P0 | 7 | Suite de regressao por fluxo |

## Plano de ondas (strangler incremental)
1. Onda 0: fundacao tecnica (build, observabilidade, seguranca baseline).
2. Onda 1: IAM e autorizacao centralizada.
3. Onda 2: cadastros nucleares (usuario/curso/disciplina/turma/modulo).
4. Onda 3: alocacoes + diario + frequencia.
5. Onda 4: notas e consultas por perfil.
6. Onda 5: relatorios/PDF stateless e descomissionamento JSP legado.

## Bounded contexts alvo
- `identity-access`
- `academic-catalog`
- `allocation`
- `teaching-diary`
- `assessment`
- `reporting`

## Criterios de aceite da auditoria
1. Cobertura de actions: 102/102 classes em `actions_catalog.csv`.
2. Cobertura de telas: 70/70 JSPs classificadas por entrada/destino/orfandade.
3. Integridade de fluxo: toda `_action` de JSP com destino resolvido (classe/JSP) ou marcada como GAP.
4. Cobertura de validações: toda ocorrência de `getErrors().add(...)` mapeada no catálogo.
5. Cobertura de dados: todas as 12 tabelas do `script.sql` presentes no modelo/matriz.
6. Coerência DAO/SQL: 107 SQLs classificados por operação, tabela e risco de concatenação.
7. Critério migration-ready: fluxos críticos com pré-condição, pós-condição e exceção testável.
8. Revisão manual amostral recomendada: ao menos 10 fluxos ponta-a-ponta (login, diário, frequência, notas, cadastros, alocações, relatórios).