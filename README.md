# S-Control

![Java 8](https://img.shields.io/badge/Java%208-57606A?style=flat)
![JSP + Servlets](https://img.shields.io/badge/JSP%20%2B%20Servlets-57606A?style=flat)
![Tomcat 8.5](https://img.shields.io/badge/Tomcat%208.5-57606A?style=flat)
![MySQL 5.7](https://img.shields.io/badge/MySQL%205.7-57606A?style=flat)
![Docker Compose](https://img.shields.io/badge/Docker%20Compose-57606A?style=flat)
[![MIT](https://img.shields.io/badge/MIT-57606A?style=flat)](LICENSE)

S-Control is a Java gradebook for teachers to record lessons, take attendance and enter grades. Students can check their own grades and absences by subject. Administrators manage courses and assign students and teachers to classes.

[Getting started](#getting-started) · [A lesson from 2010](#a-lesson-from-2010) · [Gallery](#gallery) · [Tech stack](#tech-stack) · [Tests](#tests) · [Português](README.pt-BR.md)

![Diário de Classe showing five lessons from March 2010 and the status of each attendance record and lesson plan](docs/telas/diario.jpg)

<a id="rocket-como-executar"></a>

## Getting started

> **Local use with fictional data only.** Passwords are stored in plain text and the MySQL administrator has no password. Keep the services off the public internet and use fictional student records.
>
> Compose runs [init.sql](docker/mysql/init.sql) and [seed.sql](docker/mysql/seed.sql) when it initializes an empty database. The scripts recreate tables and replace data. Back up any existing database before working with it and never run these scripts against it.

Use Docker with the Compose plugin. The first build needs internet access to download the images and Java libraries. Make sure local ports 8080 and 3306 are available. From the repository root, run

```sh
docker compose up -d --build
```

Wait for MySQL and Tomcat to start, then open [localhost:8080](http://localhost:8080/). Use `docker compose logs -f` to follow startup. The interface is in Brazilian Portuguese.

| Role | Username | Initial password | What to try |
| --- | --- | --- | --- |
| Administrator | `admin` | `admin` | Manage records, assign classes and generate PDF reports |
| Teacher | `professor` | `professor` | Record lessons, attendance and grades, then check attendance by date range |
| Student | `aluno` | `aluno` | Check personal grades and absences |

<details>
<summary>Run with Podman</summary>

On the machine used for the restoration, Docker Compose connects to Podman through the `podman-Podman` context. Check your context name with `docker context ls`.

```sh
DOCKER_CONTEXT=podman-Podman DOCKER_BUILDKIT=0 docker compose up -d --build
```

</details>

<a id="parar-e-retomar"></a>

### Stop and resume

Use `docker compose stop` to stop the services and `docker compose start` to resume. MySQL keeps records in a separate volume. Back up any changes you want to keep. Running `docker compose down --volumes` deletes that volume.

<a id="cópia-para-preservação"></a>

### Offline archive

A separate archive outside Git contains the application and MySQL images for Linux/amd64, Compose configuration, demo data and instructions. With a compatible container runtime installed, the demo can run without downloading dependencies. It uses port 18080 and its own volume.

<a id="calendar-uma-aula-de-2010"></a>

## A lesson from 2010

1. Sign in as **professor**, open **Diário de Classe** and select **Análise de Sistemas - Manhã**.
2. Leave both dates blank and click **Consultar**. The newest lessons come first. In the demo, choose **Visualizar** for **08/03/2010** (8 March) to see the lesson content and attendance for **Programação Orientada a Objetos**.
3. Open **Relatórios** and select the same class, **1º Período** and **Programação Orientada a Objetos**. Set the date range from **08/03/2010** to **15/03/2010**.
4. Sign out and sign in as **aluno**. Under **Minhas Faltas**, select **1º Período**. For **Programação Orientada a Objetos**, the student attended all four periods on 8 March and three of four on 15 March. That adds up to seven periods attended, one absence and **87.5% attendance** (shown as `87,5%`).

These dates come from the demo. With an existing database, leave the dates blank to find the lessons it contains.

<a id="camera-galeria"></a>

## Gallery

Expand each item to see the screen with demo data.

<details>
<summary>Courses</summary>

![Course list with an alphabetical index](docs/telas/cursos.jpg)

</details>

<details>
<summary>Course subjects</summary>

![Subjects assigned to the Systems Analysis course](docs/telas/vinculos.jpg)

</details>

<details>
<summary>Student grades</summary>

![Grades by course, class and subject](docs/telas/notas.jpg)

</details>

<details>
<summary>Student attendance</summary>

![Total periods, attendance and absences by subject in the first term](docs/telas/faltas.jpg)

</details>

<details>
<summary>PDF reports</summary>

![Six reports covering students, teachers, courses, subjects, modules and classes](docs/telas/relatorios.jpg)

</details>

<a id="gear-tecnologias"></a>

## Tech stack

The restoration keeps the Java project structure, JSP pages, calendar and credits from 2010. Buttons follow the original form design. The table lists the restored environment. The exact server and JDK versions used in 2010 were never recorded.

| Component | Technology |
| --- | --- |
| Interface | JSP, JSTL 1.1.2, HTML, CSS, JavaScript and DHTML Calendar 0.9.3 |
| Application | Java 8, Servlets, actions, DAOs and DTOs |
| Server | Apache Tomcat 8.5.100 |
| Database | MySQL 5.7.44, JDBC and Connector/J 5.1.6 |
| Reports | iText 1.02b |
| Local setup | [Dockerfile](Dockerfile) and [Compose](compose.yaml) |

The [Java source](src/java/br/scontrol) groups actions, queries and data for each screen. The [interface](web/HTML) uses [shared JSP fragments](web/WEB-INF) and a [stylesheet](web/CSS/style.css).

<a id="regras-da-caderneta"></a>

## Technical decisions

**Keeping one attendance record per lesson.** If a class, module, subject and date already match a lesson, the [gradebook](src/java/br/scontrol/actions/cadastro/chave/Diario.java) opens that lesson. Teachers can finish entering content without losing attendance records. If an older database contains duplicates, select the lesson by its ID. Teachers keep separate lesson content and share attendance for the class.

- **Attendance.** The original database stores how many of the four daily periods a student attended. It cannot identify which periods they missed. Pending attendance records are excluded from the calculation.
- **Grades.** Teachers enter whole numbers from 0 to 10 by course, class and subject. Leaving a field blank during bulk entry preserves the previous grade. The original database does not associate grades with modules.
- **Records.** New records start active. Administrators can change their status when editing. Leave both password fields blank to keep a user's current password.

**Connecting to MySQL.** [Database.java](src/java/br/scontrol/model/dao/Database.java) connects to MySQL at `localhost:3306`. To keep the original JDBC address, [Compose](compose.yaml) uses `network_mode: "service:db"` so Tomcat and MySQL share a network namespace. The `db` service publishes both ports on `127.0.0.1`.

<a id="white_check_mark-testes"></a>

## Tests

The [integration test](test/integracao.py) creates a disposable installation on port 18089. It covers the three roles, permissions, records, assignments, lessons, grades, attendance, all six PDFs and persistence across restarts. It also simulates concurrent submissions and queries in separate tabs.

Use Python 3 with `requests` and `beautifulsoup4`, Docker Compose and Poppler's `pdftotext` command.

```sh
python3 test/integracao.py
```

To include the [Java tests](test/br/scontrol), use a JDK that supports `javac --release 8`. Set the path to the directory containing `junit-4.13.2.jar` and `hamcrest-core-1.3.jar`. Database tests modify records. Run them only in the disposable installation.

```sh
SCONTROL_JUNIT=/caminho/dos/jars python3 test/integracao.py
```

Use Node.js 20 or later to test the password strength indicator. The application itself runs without Node.js.

```sh
node --test test/validaSenha.test.js
```

<a id="busts_in_silhouette-autores"></a>

## Origin and credits

In 2010, Lore and I developed S-Control as our capstone project for the **Systems Analysis and Development degree at FAETEC**. I never presented S-Control.

The college where we built it has since closed. I kept S-Control so I could open the gradebook again, with the same blue header and our names in the footer.

In 2014, I returned to **ETEP Faculdades** to complete the final module of my degree. That was where I presented [PFC - Personal Financial Control](https://github.com/ddcsilva/personal-financial-control) as my capstone project.

[Danilo Silva](https://github.com/ddcsilva) and Lore · FAETEC · 2010

<a id="balance_scale-licença"></a>

## License

The original S-Control code is available under the [MIT license](LICENSE). Third-party components retain their own licenses. Mihai Bazon's [DHTML Calendar 0.9.3](web/include/jscalendar-0.9.3/README) uses the GNU LGPL.
