# Auditoria Migration-Ready - SControl

## Objetivo
Produzir documentacao tecnica completa, rastreavel e testavel do legado Java JSP/Servlet para orientar migracao incremental para Spring Boot modular.

## Escopo
- Fonte de verdade: codigo deste repositorio.
- Cobertura: actions, JSPs, DAOs, SQL legado, schema e dependencias.
- Fora de escopo: alteracao do runtime legado nesta etapa.

## Metodo
1. Extracao automatizada dos inventarios CSV.
2. Reconciliacao JSP -> action -> destino.
3. Inferencia de modelo de dados e dependencias.
4. Consolidacao em documentos migration-ready com criterios testaveis.

## Limitacoes
- Ausencia de documentacao funcional historica no repositorio.
- Suite de testes automatizados efetiva inexistente.
- Build Ant indisponivel no ambiente auditado.

## Assuncoes e defaults
- Entrega em arquivos versionados no repositorio (`docs/migration`).
- Idioma dos artefatos: pt-BR.
- Baseline de modernizacao: Spring Boot modular (incremental/strangler).
- Profundidade: cobertura exaustiva do codigo encontrado.
- Fonte de verdade: repositorio atual + lacunas explicitadas em `99_gaps_hipoteses.md`.
- Sem alteracao de comportamento do sistema nesta fase (apenas auditoria/documentacao).

## Mudancas de interfaces nesta fase
- Nenhuma mudanca em API/runtime legado (`Controller`, actions, DAOs, JSPs).
- Introducao de interfaces documentais versionadas (CSV):
  - `actions_catalog.csv`: `action_id,module,action_class,entry_jsp,http_method,inputs,session_inputs,validations,error_messages,next_page,daos,tables,side_effects,auth_requirements`
  - `jsp_routes_catalog.csv`: `jsp_path,trigger_type,action_target,params_in_link_or_form,next_screen`
  - `dao_sql_inventory.csv`: `dao_class,method,operation,sql_type,tables,joins,where_source,uses_prepared_statement,sql_injection_risk`
  - `schema_inventory.csv`: `table,column,type,pk,fk,nullable,default,source,notes`

## Snapshot tecnico (2026-02-19)
- Actions mapeadas: 102
- JSPs em `web/HTML`: 70
- JSPs com guarda de sessao: 67
- Rotas JSP catalogadas: 334
- SQLs catalogados em DAO: 107
- Linhas de schema inventariadas: 53
- Tabelas inferidas: 12

## Glossario
- Action: classe Java executada pelo `Controller.fwk` via `_action`.
- Fluxo: tela-origem -> action -> tela-destino + efeitos colaterais.
- Migration-ready: especificacao com pre-condicoes, pos-condicoes e excecoes.

## Entregaveis
1. `docs/migration/01_mapa_funcional_completo.md`
2. `docs/migration/02_catalogo_endpoints_fluxos.md`
3. `docs/migration/03_matriz_dependencias.md`
4. `docs/migration/04_modelo_dados_inferido.md`
5. `docs/migration/05_checklist_migracao.md`
6. `docs/migration/99_gaps_hipoteses.md`
7. `docs/migration/data/actions_catalog.csv`
8. `docs/migration/data/jsp_routes_catalog.csv`
9. `docs/migration/data/dao_sql_inventory.csv`
10. `docs/migration/data/schema_inventory.csv`
