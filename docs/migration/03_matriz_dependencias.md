# Matriz de Dependencias

## Dependencias internas
| Dependencia | Tipo | Evidencia | Uso | Risco |
|---|---|---|---|---|
| `Controller` | Core web | `web/WEB-INF/web.xml` | Front-controller `*.fwk` | Acoplamento por string `_action` |
| `actions.*` (102) | Aplicacao | `src/java/br/scontrol/actions` | Regras e transicoes | Alto acoplamento com JSP/sessao |
| DAOs (12) | Persistencia | `src/java/br/scontrol/model/dao` | CRUD e consultas | SQL inline e dinamico |
| DTO/Helpers | ViewModel | `src/java/br/scontrol/model/dto` + `view/cadastro` | Suporte a JSP/JSTL | Regra de view misturada com negocio |

## Dependencias externas
| Dependencia | Tipo | Evidencia | Uso | Risco de migração |
|---|---|---|---|---|
| MySQL (`com.mysql.jdbc.Driver`) | Banco | `Database.java` | Persistencia principal | Config hardcoded e credenciais fracas |
| Servlet 2.5 | App server | `web.xml` | Runtime web legado | Upgrade obrigatorio para stack moderna |
| `CopyLibs` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Moderado |
| `iText` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Alto (versao antiga) |
| `jstl11` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Moderado |
| `junit` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Moderado |
| `junit_4` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Moderado |
| `MySQLDriver` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Alto (driver legado) |
| `Pager` | Biblioteca | `lib/nblibraries.properties` | Build/runtime legado | Moderado |

## Dependencias operacionais
- Sessao HTTP stateful para navegar e manter contexto de negocio.
- I/O de arquivo para PDF via `getRealPath` e streams de arquivo.
- Build Ant/NetBeans legado; ambiente auditado sem `ant` instalado.

## Componentes ausentes/obsoletos
- `ControllerAjax` mapeado em `*.ajx` sem actions concretas.
- Teste existente e prototipo com `fail()`.
- Stored procedures presentes em script, mas runtime observado usa SQL inline.