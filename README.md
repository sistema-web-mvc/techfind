# 🔍 TechFind — Achados e Perdidos do IFTM

> Projeto MVP da disciplina **Projeto Sistema Web MVC e SQL**  
> Professor: Edson Angoti Júnior · IFTM Campus Uberlândia Centro · 2026/2

## 1. O problema

No campus, quem perde ou encontra um objeto (garrafa, carregador, carteirinha, chaves) depende de avisos em grupos de mensagem ou de cartazes. As informações ficam espalhadas e o dono raramente encontra o que perdeu.

O **TechFind** centraliza esses avisos: qualquer pessoa publica um item perdido ou encontrado, busca na lista e fala com quem publicou. Quando o objeto volta para o dono, o item é marcado como devolvido.

## 2. Funcionalidades

| # | Funcionalidade | Onde |
|---|---|---|
| RF01 | Listar os itens em cards, do mais recente para o mais antigo | `/` |
| RF02 | Ver o detalhe de um item e o contato de quem publicou | `/itens/{id}` |
| RF03 | Publicar um item perdido ou encontrado | `/itens/novo` |
| RF04 | Editar um item | `/itens/{id}/editar` |
| RF05 | Excluir um item (POST, com confirmação) | botão Excluir |
| RF06 | Marcar um item como devolvido | botão Marcar como devolvido |
| RF07 | Buscar por título, descrição, categoria ou local (SQL com `LIKE ?`) | caixa de busca da home |
| RF08 | Validar o formulário e mostrar o erro em cada campo | formulário |
| RF09 | Impedir item duplicado (mesmo título, local, data e e-mail) | regra no Service |
| RF10 | Página de erro própria para item inexistente (404) e outros erros | `/itens/999` |

## 3. Tecnologias

Java 21 · Spring Boot 4.1 (Spring MVC) · Thymeleaf · Spring JDBC (`JdbcTemplate`, SQL escrito pela equipe) · Banco H2 em memória · Bean Validation · Bootstrap 5.3 · Maven

## 4. Arquitetura (MVC em camadas)

~~~
Navegador → ItemController → ItemService → ItemRepository (SQL com ?) → H2
        ← View Thymeleaf  ← Model           ← RowMapper            ←
~~~

| Camada | Classe/arquivo | Responsabilidade |
|---|---|---|
| Model | `Item`, `TipoItem` | Dados do item e regras de validação (`@NotBlank`, `@Email`...) |
| Repository | `ItemRepository` | Todo o SQL, sempre com parâmetros `?` |
| Service | `ItemService` | Regras de negócio (busca vazia, item duplicado) |
| Controller | `ItemController` | Recebe a requisição, chama o Service e escolhe a view |
| View | `templates/*.html` | Páginas Thymeleaf com layout em fragments e Bootstrap |

## 5. Banco de dados (`schema.sql`)

~~~sql
CREATE TABLE item (
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    tipo             VARCHAR(20)  NOT NULL,   -- 'PERDIDO' ou 'ENCONTRADO'
    titulo           VARCHAR(100) NOT NULL,
    descricao        VARCHAR(500),
    categoria        VARCHAR(50)  NOT NULL,
    localizacao      VARCHAR(50)  NOT NULL,
    data_ocorrencia  DATE         NOT NULL,
    nome_contato     VARCHAR(100) NOT NULL,
    email_contato    VARCHAR(100) NOT NULL,
    telefone_contato VARCHAR(20),
    devolvido        BOOLEAN      NOT NULL DEFAULT FALSE
);
~~~

O `data.sql` carrega 5 itens de exemplo. Como o H2 está em memória, **os dados voltam a esses 5 itens toda vez que a aplicação reinicia**. Para o MVP isso é aceitável; numa versão real, o banco seria um arquivo ou um servidor (PostgreSQL, MySQL).

## 6. Como executar

Pré-requisito: **Java 21** (`java -version`). O Maven vem junto no projeto (`mvnw`).

**Pelo código:**

~~~bash
git clone https://github.com/sistema-web-mvc/techfind.git
cd techfind
./mvnw spring-boot:run        # no Windows: .\mvnw.cmd spring-boot:run
~~~

Abra http://localhost:8080.

**Pelo .jar:**

~~~bash
./mvnw clean package          # gera target/techfind-0.0.1-SNAPSHOT.jar
java -jar target/techfind-0.0.1-SNAPSHOT.jar
~~~

**Variáveis de ambiente** (todas opcionais):

| Variável | Padrão | Para quê |
|---|---|---|
| `PORT` | 8080 | Porta do servidor |
| `DB_URL` | `jdbc:h2:mem:techfind` | Endereço do banco |
| `DB_USER` / `DB_PASSWORD` | `sa` / vazio | Usuário e senha do banco |
| `H2_CONSOLE` | true | Liga o console do H2 em `/h2-console` (desligar em produção) |

Exemplo no PowerShell: `$env:PORT="9090"; $env:H2_CONSOLE="false"; java -jar target\techfind-0.0.1-SNAPSHOT.jar`

## 7. Telas

| Lista | Busca |
|---|---|
| ![Lista](docs/img/01-lista.png) | ![Busca](docs/img/02-busca.png) |
| **Detalhe** | **Validação** |
| ![Detalhe](docs/img/03-detalhe.png) | ![Validação](docs/img/04-validacao.png) |
| **Item duplicado** | **Mensagem de sucesso** |
| ![Duplicado](docs/img/05-duplicacao.png) | ![Mensagem](docs/img/06-mensagem-flash.png) |
| **Página 404** | |
| ![404](docs/img/07-erro-404.png) | |

## 8. Equipe

| Integrante | Principais contribuições |
|---|---|
| Alfredo Vicente | README, criar item, páginas de erro |
| Felipe Alcântara de Assis | Repository, mensagens flash, .jar e variáveis de ambiente, fragments do layout |
| Felipe Nogueira Furtado | Layout, tipo do item, excluir item, busca |
| Lorrane Yamada | Classe Item, editar item, regra de item duplicado |
| Luanny Victória Araújo Saito | schema.sql e data.sql, marcar como devolvido, validação, capturas de tela |

## 9. Entregas

Cada entrega está marcada com uma tag: `e2`, `e3`, `e4` e **`v1.0`** (versão final). O histórico completo está nos Pull Requests do repositório.