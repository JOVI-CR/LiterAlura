# 📚 LiterAlura - Catálogo de Livros  

## 📖 Sobre o Projeto  
**LiterAlura** é uma aplicação de console desenvolvida como parte do **Challenge ONE - Java - Back-end** da Oracle Next Education em parceria com a Alura.  
O projeto consiste em um catálogo de livros interativo que consome a **API pública Gutendex** para buscar informações sobre livros e autores, permitindo ao usuário salvá-los e consultá-los em um banco de dados **PostgreSQL**.  

---

## ✨ Funcionalidades  
A aplicação oferece um menu interativo com as seguintes opções:  

- **Buscar livro pelo título**: Consulta a API Gutendex, exibe os dados do primeiro resultado encontrado e salva o livro e seu autor no banco de dados, evitando duplicatas.  
- **Listar livros registrados**: Exibe uma lista de todos os livros salvos no banco de dados.  
- **Listar autores registrados**: Mostra uma lista de todos os autores salvos, incluindo os livros de sua autoria que estão no catálogo.  
- **Listar autores vivos em um determinado ano**: Permite ao usuário inserir um ano e exibe uma lista de autores que estavam vivos naquele período.  
- **Listar livros em um determinado idioma**: Apresenta um submenu para o usuário escolher um idioma e exibe todos os livros registrados naquela língua.  

---

## 🛠️ Tecnologias Utilizadas  
- **Java 17**: Linguagem principal do projeto.  
- **Spring Boot**: Framework para criação da aplicação, gerenciando dependências e configurações.  
- **Spring Data JPA**: Para facilitar a persistência e consulta de dados no banco de dados.  
- **PostgreSQL**: Banco de dados relacional utilizado para armazenar os livros e autores.  
- **Jackson**: Biblioteca para desserialização da resposta JSON da API em objetos Java.  
- **Maven**: Ferramenta para gerenciamento de dependências e build do projeto.  

---

## 🏗️ Estrutura e Arquitetura  

O projeto foi organizado em pacotes, seguindo o princípio de **responsabilidade única**:  

- **principal**: Contém a classe `Principal`, responsável pela interação com o usuário, exibição do menu e orquestração das chamadas de serviço.  
- **model**: Contém as classes de modelo (`Dados...` *records* para a API) e as entidades JPA (`Autor`, `Livro`) que mapeiam as tabelas do banco de dados.  
- **service**: Inclui as classes de serviço, como `ConsumoApi` (para fazer requisições HTTP) e `ConverteDados` (para processar o JSON).  
- **repository**: Contém as interfaces que estendem `JpaRepository` (`AutorRepository`, `LivroRepository`), permitindo o acesso aos dados sem a necessidade de escrever SQL manualmente.  

---

## 🔄 Fluxo da Aplicação  

1. A aplicação inicia e a classe `Principal` exibe o menu.  
2. O usuário escolhe uma opção.  
3. Para buscas na web, a `Principal` chama o `ConsumoApi`.  
4. A resposta JSON é processada pelo `ConverteDados`, que a transforma em objetos *record*.  
5. Os dados são convertidos em entidades (`Autor`, `Livro`).  
6. A `Principal` utiliza os **Repositories** para salvar ou consultar as entidades no banco de dados PostgreSQL.  
7. Os resultados são formatados e exibidos ao usuário no console.  

---

## 🚀 Como Executar  

### Pré-requisitos:  
- **Java JDK 17** ou superior.  
- **Maven 4.0** ou superior.  
- **PostgreSQL 16** ou superior, com um banco de dados criado chamado `literalura`.  

### Configuração:  
1. Clone o repositório.  
2. No arquivo `src/main/resources/application.properties`, configure a **URL** do seu banco de dados, seu **usuário** e sua **senha** do PostgreSQL.  

### Execução:  
1. Abra o projeto em sua IDE (ex: IntelliJ).  
2. Execute a classe `CatalogoLivrosApplication.java`.  

---

## 👨‍💻 Autor  
João Vítor C. Rocha  

🔗 [LinkedIn](https://www.linkedin.com/in/joao-vitor-carlos-da-rocha/)  
🐙 [GitHub](https://github.com/JOVI-CR)  
