# Gaps e Hipoteses

## Gaps tecnicos e operacionais
| Gap | Impacto | Evidencia | Validacao recomendada |
|---|---|---|---|
| Regras operacionais fora do codigo | Alto | Nao ha documentacao de processo no repo | Entrevistas e BPM AS-IS |
| Politica real de acesso por perfil | Alto | Legado depende majoritariamente de guarda JSP | Matriz de autorizacao com negocio |
| Dados reais de producao/volumetria | Alto | Repo contem apenas script base | Profiling controlado no banco legado |
| Jobs/batches externos | Medio | Ausencia de jobs versionados | Inventario de servidor e agendadores |
| Infra operacional (backup/monitoracao/deploy) | Medio | Sem docs IaC no repositorio | Levantamento com equipe de infra |

## Referencias de rota nao resolvidas
- `cadastro.nota.Gravar`

## JSPs potencialmente orfas
- `web/HTML/menuProfessor/relatorioMes.jsp`

## Hipoteses adotadas
- Fonte de verdade desta auditoria: artefatos versionados no repositorio.
- Regras nao observadas em codigo foram marcadas como gap e nao como fato.
- Stored procedures foram tratadas como legado auxiliar (nao caminho principal observado).