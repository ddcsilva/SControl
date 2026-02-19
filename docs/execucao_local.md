# Guia Completo de Execucao Local do SControl (Windows, Compatibilidade Legada)

## 1. Objetivo e escopo

Este guia mostra, ponta a ponta, como executar o SControl localmente em ambiente de desenvolvimento no Windows.

Escopo desta entrega:
- Subir o legado Java Web (JSP/Servlet) localmente.
- Configurar banco MySQL com schema e seed.
- Compilar e publicar sem Ant.
- Validar funcionamento com smoke tests.
- Resolver falhas comuns com troubleshooting.

Fora de escopo:
- Alterar comportamento funcional do sistema.
- Migrar stack para Spring Boot nesta etapa.
- Produzir configuracao de producao.

Limitacao conhecida e relevante:
- `build.xml` depende de `nbproject/build-impl.xml`, mas a pasta `nbproject` nao esta no repositorio. Portanto, este guia nao usa Ant.

## 2. Arquitetura minima para rodar

Evidencias no repositorio:
- `web/WEB-INF/web.xml`: app `web-app` 2.5, `Controller` mapeado em `*.fwk` e `ControllerAjax` em `*.ajx`.
- `web/META-INF/context.xml`: context path `/SControl`.
- `web/index.jsp`: redirect inicial para `/SControl/Controller.fwk?_action=HTML/login/login.jsp`.
- `src/java/br/scontrol/model/dao/Database.java`: JDBC hardcoded em `jdbc:mysql://localhost:3306/scontrol`, usuario `root`, senha vazia.
- `lib/nblibraries.properties`: dependencias legadas (JSTL 1.1, iText 1.02b, MySQL Connector 5.1.6, Pager Taglib).

Stack alvo para compatibilidade:
- JDK 8 (obrigatorio para reduzir risco de incompatibilidade).
- Apache Tomcat 8.5.x.
- MySQL Server 5.7.x (com cliente `mysql`).
- PowerShell (execucao dos comandos deste guia).

Antes de executar:
- Ajuste sempre os caminhos de exemplo (`$REPO`, `$JAVA_HOME`, `$CATALINA_HOME`) para os caminhos reais da sua maquina.

## 3. Pre-requisitos (versoes fixas)

### 3.1 Versoes recomendadas

- Windows 10/11.
- JDK 8 (ex.: `1.8.0_202+`).
- Tomcat 8.5.x (nao usar Tomcat 10+, pois muda namespace `javax` -> `jakarta`).
- MySQL 5.7.x.

### 3.2 Verificacao rapida do ambiente

Execute no PowerShell:

```powershell
java -version
javac -version
mysql --version
```

Validacao esperada:
- `java` e `javac` mostram versao 1.8.x.
- `mysql` responde com cliente 5.7.x.

Se `java` mostrar 21.x (ou outra versao), force JDK 8 para esta sessao:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
java -version
javac -version
```

### 3.3 Instalacao dos componentes base

Siga esta ordem para evitar retrabalho:

1. Instalar JDK 8
   - Instale uma distribuicao JDK 8 (ex.: Temurin 8 x64).
   - Confirme pasta final (exemplo): `C:\Program Files\Java\jdk1.8.0_202`.
2. Instalar Tomcat 8.5.x
   - Baixe o pacote ZIP do Tomcat 8.5.x.
   - Extraia em caminho simples (ex.: `C:\apache-tomcat-8.5.100`).
   - Nao use Tomcat 10+ para este legado.
3. Instalar MySQL Server 5.7.x + cliente
   - Instale MySQL Community Server 5.7.
   - Garanta que o binario `mysql.exe` esteja em `PATH` (ou use caminho completo nos comandos).
   - Crie/ajuste usuario `root` para acesso local de desenvolvimento.

Validacao esperada:
- `java`, `javac` e `mysql` respondem no terminal.
- Pasta do Tomcat existe e contem `bin\startup.bat`.

## 4. Dependencias Java obrigatorias (JARs)

O repositorio nao versiona os binarios em `web/WEB-INF/lib`. Eles precisam ser providenciados localmente.

Crie a pasta de libs no projeto:

```powershell
$REPO = "D:\Projetos\SControl"
New-Item -ItemType Directory -Force -Path "$REPO\web\WEB-INF\lib" | Out-Null
```

Copie os JARs abaixo para `web/WEB-INF/lib`:
- `itext-1.02b.jar`
- `jstl.jar`
- `standard.jar`
- `mysql-connector-java-5.1.6-bin.jar` (ou 5.1.x com `com.mysql.jdbc.Driver`)
- `pager-taglib.jar`

Observacao:
- `pager-src.jar` pode existir no legado, mas nao eh obrigatorio para runtime.

Origem das dependencias (ordem recomendada):
1. Backup antigo do projeto/servidor legado (mais seguro para compatibilidade).
2. Repositorios publicos para artefatos equivalentes (quando disponiveis), mantendo os mesmos nomes/versoes.
3. Para `pager-taglib.jar`, priorize copia de ambiente legado, pois nem sempre existe coordenada moderna padronizada.

Validacao automatica (falha se faltar JAR):

```powershell
$REPO = "D:\Projetos\SControl"
$LIB_DIR = Join-Path $REPO "web\WEB-INF\lib"
$required = @(
  "itext-1.02b.jar",
  "jstl.jar",
  "standard.jar",
  "mysql-connector-java-5.1.6-bin.jar",
  "pager-taglib.jar"
)

$missing = $required | Where-Object { -not (Test-Path (Join-Path $LIB_DIR $_)) }
if ($missing.Count -gt 0) {
  Write-Error ("Faltam JARs obrigatorios: " + ($missing -join ", "))
  throw "Dependencias incompletas."
}

Write-Host "OK: todas as dependencias obrigatorias estao presentes em $LIB_DIR"
```

Validacao esperada:
- Mensagem `OK: todas as dependencias obrigatorias...`.

## 5. Configuracao do banco (MySQL 5.7)

### 5.0 Garantir que o servico MySQL esta ativo

```powershell
Get-Service *mysql*
# Exemplo (ajuste o nome conforme seu ambiente):
# Start-Service MySQL57
```

Validacao esperada:
- Servico MySQL em estado `Running`.

### 5.1 Criar schema

```powershell
mysql -u root -p -e "CREATE DATABASE IF NOT EXISTS scontrol CHARACTER SET latin1 COLLATE latin1_swedish_ci;"
```

Se seu `root` local estiver sem senha, remova `-p`.

### 5.2 Normalizar script SQL para MySQL 5.7

O script legado usa `TYPE=INNODB`, que deve virar `ENGINE=InnoDB`.

```powershell
$REPO = "D:\Projetos\SControl"
$SRC_SQL = Join-Path $REPO "src\java\br\scontrol\script\script.sql"
$WORK_SQL = Join-Path $env:TEMP "scontrol_script_mysql57.sql"

(Get-Content $SRC_SQL -Raw).Replace("TYPE=INNODB", "ENGINE=InnoDB") | Set-Content -Path $WORK_SQL -Encoding ASCII

Write-Host "Script normalizado em: $WORK_SQL"
```

Validacao esperada:
- Arquivo temporario gerado sem erro.

### 5.3 Importar DDL + seed

```powershell
$WORK_SQL = Join-Path $env:TEMP "scontrol_script_mysql57.sql"
```

Com `root` sem senha:

```powershell
Get-Content $WORK_SQL | mysql -u root scontrol
```

Com senha:

```powershell
Get-Content $WORK_SQL | mysql -u root -p scontrol
```

### 5.4 Validar carga

```powershell
mysql -u root -e "USE scontrol; SHOW TABLES;"
mysql -u root -e "USE scontrol; SELECT usuario, senha, tipo, ativo FROM Usuarios WHERE usuario IN ('admin','professor','aluno');"
```

Validacao esperada:
- Tabelas como `Usuarios`, `Cursos`, `Disciplinas`, `Turmas`, `Modulos`, `Notas`, etc.
- Usuarios seed retornados:
  - `admin / admin`
  - `professor / professor`
  - `aluno / aluno`

## 6. Conexao JDBC do legado (sem alterar codigo)

Contrato atual no codigo (`src/java/br/scontrol/model/dao/Database.java`):
- Driver: `com.mysql.jdbc.Driver`
- URL: `jdbc:mysql://localhost:3306/scontrol`
- Usuario: `root`
- Senha: vazia

Trilha recomendada para esta fase:
- Alinhar o MySQL local a esse contrato.
- Tratar isso como configuracao de desenvolvimento local.
- Nao alterar `Controller`, actions, DAOs ou JSPs nesta etapa.

## 7. Build e deploy sem Ant (exploded no Tomcat)

### 7.1 Definir caminhos e limpar deploy anterior

```powershell
$REPO = "D:\Projetos\SControl"
$CATALINA_HOME = "C:\apache-tomcat-8.5.100"
$JAVA_HOME = "C:\Program Files\Java\jdk1.8.0_202"
$APP_DIR = Join-Path $CATALINA_HOME "webapps\SControl"

$env:JAVA_HOME = $JAVA_HOME
$env:Path = "$JAVA_HOME\bin;$env:Path"

if (Test-Path $APP_DIR) {
  Remove-Item -Recurse -Force $APP_DIR
}
New-Item -ItemType Directory -Force -Path $APP_DIR | Out-Null
```

Validacao esperada:
- Pasta `webapps\SControl` limpa e recriada.

### 7.2 Publicar camada web (JSP, HTML, WEB-INF)

```powershell
Copy-Item (Join-Path $REPO "web\*") $APP_DIR -Recurse -Force
New-Item -ItemType Directory -Force -Path (Join-Path $APP_DIR "WEB-INF\classes") | Out-Null
```

Validacao esperada:
- `webapps\SControl\WEB-INF\web.xml` existe.
- `webapps\SControl\WEB-INF\lib` contem os JARs obrigatorios.

### 7.3 Compilar Java para `WEB-INF/classes`

```powershell
$SRC_DIR = Join-Path $REPO "src\java"
$CLASSES_DIR = Join-Path $APP_DIR "WEB-INF\classes"
$SERVLET_API = Join-Path $CATALINA_HOME "lib\servlet-api.jar"
$CP = "$SERVLET_API;$(Join-Path $REPO 'web\WEB-INF\lib\*')"
$SOURCES_FILE = Join-Path $env:TEMP "scontrol_sources.txt"

Get-ChildItem -Path $SRC_DIR -Recurse -Filter *.java |
  Select-Object -ExpandProperty FullName |
  Set-Content -Path $SOURCES_FILE -Encoding ASCII

& "$JAVA_HOME\bin\javac.exe" `
  -source 1.8 -target 1.8 `
  -encoding windows-1252 `
  -classpath $CP `
  -d $CLASSES_DIR `
  "@$SOURCES_FILE"

if ($LASTEXITCODE -ne 0) {
  throw "Falha na compilacao."
}
```

Validacao esperada:
- Compilacao sem erro.
- Classe principal presente:

```powershell
Test-Path (Join-Path $APP_DIR "WEB-INF\classes\br\scontrol\controller\Controller.class")
```

Retorno esperado: `True`.

### 7.4 Subir Tomcat

```powershell
& (Join-Path $CATALINA_HOME "bin\startup.bat")
Start-Sleep -Seconds 5
Get-ChildItem (Join-Path $CATALINA_HOME "logs") | Sort-Object LastWriteTime -Descending | Select-Object -First 5 Name,LastWriteTime
```

Validacao esperada:
- Tomcat iniciado.
- Logs recentes em `logs\`.

Para desligar:

```powershell
& (Join-Path $CATALINA_HOME "bin\shutdown.bat")
```

## 8. Acesso e validacao funcional (smoke tests)

### 8.1 URL de entrada

Abra no navegador:

`http://localhost:8080/SControl/`

Validacao esperada:
- Redireciona para login via `Controller.fwk?_action=HTML/login/login.jsp`.

### 8.2 Logins seed

Teste os usuarios:
- `admin / admin`
- `professor / professor`
- `aluno / aluno`

Validacao esperada:
- `admin` abre menu de administrador.
- `professor` abre menu de professor.
- `aluno` abre menu de aluno.

### 8.3 Fluxos minimos

Valide pelo menos:
- 1 listagem de cadastro (ex.: cursos, turmas, disciplinas ou usuarios).
- 1 fluxo de relatorio/PDF (geracao + download).

Observacao:
- Fluxos PDF gravam arquivo em caminho resolvido por `request.getRealPath(...)`; permissao de escrita no deploy e necessaria.

## 9. Troubleshooting (causa -> correcao)

| Sintoma | Causa provavel | Correcao |
|---|---|---|
| `ClassNotFoundException: com.mysql.jdbc.Driver` | JAR MySQL ausente ou versao incorreta | Garantir `mysql-connector-java-5.1.6-bin.jar` em `web/WEB-INF/lib` e redeploy |
| Erro JSTL/taglib (`java.sun.com/jsp/jstl`) | `jstl.jar` e/ou `standard.jar` ausentes | Copiar ambos para `web/WEB-INF/lib`, redeploy e reiniciar Tomcat |
| Erro pager taglib (`http://jsptags.com/tags/navigation/pager`) | `pager-taglib.jar` ausente | Copiar `pager-taglib.jar` para `web/WEB-INF/lib` |
| Falha SQL em `TYPE=INNODB` | Script nao normalizado para MySQL 5.7 | Substituir para `ENGINE=InnoDB` e reimportar |
| `404` em `/SControl` | Deploy fora do contexto esperado | Confirmar app em `webapps\SControl` e URL `http://localhost:8080/SControl/` |
| Login falha com erro de conexao | JDBC hardcoded difere do banco local | Ajustar MySQL local para `localhost:3306/scontrol`, `root` e senha vazia (somente dev) |
| Erro ao gerar/baixar PDF | Sem permissao de escrita em pasta do app | Executar Tomcat com permissao de escrita em `webapps\SControl` |
| Compilacao/execucao instavel com Java 21 | Incompatibilidade com stack legada | Forcar JDK 8 no terminal e no Tomcat (`JAVA_HOME`) |
| `ant` nao funciona | `nbproject/build-impl.xml` ausente | Nao usar Ant; seguir build manual com `javac` deste guia |
| Erros de classe `javax.servlet` | `servlet-api.jar` fora do classpath de compilacao | Garantir `$CATALINA_HOME\lib\servlet-api.jar` no `-classpath` do `javac` |

## 10. Checklist final de prontidao local (OK/FAIL)

Marque `OK` ou `FAIL`:

| Item | Status |
|---|---|
| JDK 8 ativo no terminal (`java -version`) |  |
| MySQL 5.7 ativo e acessivel (`mysql --version`) |  |
| `web/WEB-INF/lib` com 5 JARs obrigatorios |  |
| Banco `scontrol` criado com charset `latin1` |  |
| Script SQL importado sem erro |  |
| Seeds `admin/professor/aluno` presentes |  |
| Compilacao para `WEB-INF/classes` concluida |  |
| Tomcat 8.5 iniciado sem erro critico |  |
| Acesso `http://localhost:8080/SControl/` funcionando |  |
| Login `admin/admin` funcionando |  |
| Login `professor/professor` funcionando |  |
| Login `aluno/aluno` funcionando |  |
| Fluxo de listagem validado |  |
| Fluxo de PDF (gerar + baixar) validado |  |

## 11. Casos de teste de aceitacao do documento

1. `TC-PREREQ`: em Windows sem Docker/Ant, usuario instala/verifica prerequisitos com este guia.
2. `TC-DB-SETUP`: schema `scontrol` criado e import do SQL sem erro de sintaxe.
3. `TC-DB-SEED`: usuarios seed retornam em consulta SQL.
4. `TC-BUILD`: compilacao gera classes em `WEB-INF/classes` sem usar `ant`.
5. `TC-DEPLOY`: aplicacao sobe no contexto `/SControl`.
6. `TC-LOGIN-ADMIN`: `admin/admin` redireciona para menu de administrador.
7. `TC-LOGIN-PROF`: `professor/professor` redireciona para menu de professor.
8. `TC-LOGIN-ALUNO`: `aluno/aluno` redireciona para menu de aluno.
9. `TC-PDF`: acao de relatorio gera/baixa PDF sem erro de permissao.
10. `TC-TROUBLESHOOT`: erro induzido de dependencias encontra correcao objetiva na secao de troubleshooting.

## 12. Assuncoes e defaults

- Ambiente alvo: Windows 10/11 com PowerShell.
- Execucao local de desenvolvimento, nao producao.
- Stack congelada para compatibilidade legada (Tomcat 8.5, JDK 8, MySQL 5.7).
- Sem mudanca funcional do sistema nesta fase.
- Dependencias binarias sao providenciadas manualmente.
- Sem Docker como trilha principal.
