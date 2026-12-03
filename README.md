# 🎸 LojaMusica

Sistema de gerenciamento de uma loja de instrumentos musicais, desenvolvido em Java com o objetivo de organizar as principais operações do negócio, como cadastro de usuários, gerenciamento de instrumentos, compras, pagamentos e serviços de luthieria.

## 📌 Sobre o projeto

O **LojaMusica** é um projeto desenvolvido utilizando Programação Orientada a Objetos (POO), aplicando conceitos como encapsulamento, herança, abstração, enums e tratamento de exceções.

O sistema contempla diferentes tipos de instrumentos musicais e funcionalidades relacionadas à comercialização e manutenção desses produtos.

## 🚀 Funcionalidades e entidades

O projeto possui uma estrutura organizada para representar as seguintes entidades:

- **Usuários:** gerenciamento dos dados dos usuários.
- **Instrumentos:** representação dos instrumentos disponíveis na loja.
- **Tipos de instrumentos:** violão, guitarra, contrabaixo e bateria.
- **Compras:** organização das compras realizadas.
- **Itens de compra:** associação entre compras e instrumentos.
- **Pagamentos:** representação dos pagamentos e seus respectivos status.
- **Luthiers:** cadastro de profissionais especializados.
- **Chamados:** gerenciamento de solicitações de serviços de manutenção e avaliação de instrumentos.

## 🛠️ Tecnologias utilizadas

- **Java** — linguagem de programação.
- **Maven** — gerenciamento de dependências e construção do projeto.
- **MySQL** — banco de dados relacional.
- **Git e GitHub** — versionamento e hospedagem do código-fonte.

## 📂 Estrutura do projeto

```text
LojaMusica/
├── database/
│   └── script_banco.sql
├── src/
│   └── main/
│       └── java/
│           └── lojamusica/
│               ├── enums/
│               ├── exception/
│               ├── model/
│               ├── util/
│               └── Main.java
├── .gitignore
├── pom.xml
└── README.md
```

### Organização dos pacotes

| Pacote | Responsabilidade |
|---|---|
| `enums` | Definição de tipos e status utilizados no sistema. |
| `exception` | Exceções personalizadas para validação e tratamento de erros. |
| `model` | Classes que representam as entidades do sistema. |
| `util` | Classes utilitárias, incluindo a conexão com o banco de dados. |

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java (versão compatível com o projeto).
- Maven.
- MySQL.

### 1. Clone o repositório

```bash
git clone https://github.com/sophiamenez/projeto-java.git
```

### 2. Acesse a pasta do projeto

```bash
cd projeto-java
```

### 3. Compile o projeto

```bash
mvn clean compile
```

### 4. Configure o banco de dados

O script SQL está disponível em `database/script_banco.sql`.

A configuração da conexão com o MySQL está centralizada na classe `ConexaoFactory`, localizada no pacote `util`.

### 5. Execute a aplicação

Abra o projeto em uma IDE compatível com Java, como IntelliJ IDEA, e execute a classe `Main.java`.

## 📚 Conceitos aplicados

Durante o desenvolvimento, são trabalhados conceitos importantes de programação:

- Programação Orientada a Objetos.
- Encapsulamento e herança.
- Organização em pacotes.
- Validação de dados.
- Tratamento de exceções.
- Integração com banco de dados relacional.

## 👩‍💻 Desenvolvedora

Desenvolvido por **Sophia Menezes**.

[GitHub — sophiamenez](https://github.com/sophiamenez)

---

*Projeto desenvolvido para fins acadêmicos e de aprendizado em desenvolvimento Java.*

## 📊 Diagrama UML

O diagrama abaixo apresenta a estrutura de classes do sistema LojaMusica, incluindo seus atributos, métodos, relacionamentos e heranças.

![Diagrama UML LojaMusica](docs/LojaMusica.png)
