# 🐕 Sistema Clínica Veterinária - Projeto final curso Back-end

O sistema permite realizar operações completas de CRUD (Create, Read, Update e Delete) para o gerenciamento de pets e usuários, contemplando diferentes perfis de acesso: CLIENTE e ADMIN.

A aplicação foi desenvolvida utilizando Java e Spring Boot, aplicando conceitos de arquitetura em camadas, persistência de dados com Spring Data JPA, transferência de informações por meio de DTOs, validação de dados e autenticação com Spring Security.

---

# 🚀 Tecnologias Utilizadas

  -  Java 17+
  -  Spring Boot
  -  Spring Web
  -  Spring Data JPA
  -  DTOs (Data Transfer Objects)
  -  Spring Security
  -  Maven
  -  MariaDB
  -  Postman

---

 ## 🧠 Arquitetura do Projeto

O projeto utiliza uma arquitetura em camadas (Layered Architecture), seguindo o padrão de organização do ecossistema Spring Boot, com separação clara de responsabilidades:

```
api.clinica.veterinaria
│
├── controllers → Exposição da API e tratamento de requisições HTTP  
│   └── PetController, UserController
│
├── services → Regras de negócio da aplicação  
│   └── PetService, UserService
│
├── repositories → Acesso a dados via Spring Data JPA  
│   └── PetRepository, UserRepository
│
├── entities → Mapeamento das entidades do banco de dados  
│   └── Pet, User
│
├── dtos → Objetos de transferência de dados (DTOs)  
│   └── PetRequest, PetResponse, UserRequest, UserResponse
│
├── enums → Definição de tipos de perfil (CLIENTE, ADMIN)  
│   └── Perfil
│
├── exceptions → Definição de exceções customizadas  
│   └── RecursoNaoEncontradoException, DadosInvalidosException
│
└── config → Configuração de segurança e recursos  
    └── SegurancaConfig
```

---

### 🎯 Objetivo da Arquitetura

  -  Baixo acoplamento entre camadas
  -  Melhor organização e legibilidade do código
  -  Facilidade de manutenção e escalabilidade
  -  Uso de DTOs para controle de entrada e saída de dados
  -  Padronização no tratamento de erros
  -  Implementação de segurança HTTP Basic via Spring Security

---

# 🗄️ Banco de Dados e Segurança

A aplicação utiliza o MariaDB como sistema gerenciador de banco de dados (SGBD), responsável pelo armazenamento e pela persistência das informações de pets e usuários.

A integração com o banco é realizada por meio do Spring Data JPA, facilitando as operações de consulta, inserção, atualização e remoção de registros.

As configurações de conexão e demais propriedades da aplicação são definidas no arquivo `application.properties`.

### 🔐 Segurança e Autenticação

A segurança da API é implementada utilizando o Spring Security, com autenticação HTTP Basic para proteger o acesso aos endpoints.

Para fins de desenvolvimento e testes, são utilizadas as seguintes credenciais de exemplo:
    
| Método | Credencial                   |
|--------|------------------------------|
|Usuário | exemplo_user                 |
|Senha   | exemplo_senha                |

O projeto também utiliza um enum Perfil para representar os tipos de usuários disponíveis no sistema:

- CLIENTE

- ADMIN

---

# 📦 Funcionalidades da API

🐾 Gerenciamento de Pets
- Cadastro de pets com informações como nome, espécie e data de nascimento.
- Consulta de todos os pets cadastrados.
- Busca de um pet específico por ID.
- Atualização das informações de um pet.
- Remoção de registros de pets.

👤 Gerenciamento de Usuários

- Cadastro de usuários com nome e perfil de acesso.
- Consulta de todos os usuários cadastrados.
- Busca de um usuário específico por ID.
- Atualização das informações de um usuário.
- Remoção de registros de usuários.

---

# 📌 Validações e Regras

A aplicação utiliza mecanismos de validação para garantir a integridade das informações recebidas pelas requisições HTTP.

Entre os recursos aplicados, destacam-se:

- Bean Validation: utilização de anotações de validação, como @Valid, para verificar os dados recebidos.
- DTOs: estruturação e validação dos dados de entrada e saída da API.
- Enums: padronização dos perfis de usuário, limitando os valores possíveis a CLIENTE e ADMIN.
- Exceções personalizadas: implementação de classes específicas para representar situações como recursos não encontrados e dados inválidos.

Esses mecanismos contribuem para uma aplicação mais consistente, organizada e confiável

---

# 🎯 Objetivos do Projeto

O desenvolvimento do projeto permitiu aplicar e consolidar conhecimentos fundamentais de desenvolvimento back-end, incluindo:

  -  Construir uma API REST com Spring Boot
  -  Aplicar arquitetura em camadas
  -  Praticar persistência com banco de dados relacional (MariaDB)
  -  Implementar segurança HTTP Basic via Spring Security
  -  Utilizar DTOs para melhor controle de dados
  -  Validar dados com anotações @Valid e tratamento de exceções
  -  Documentar a API com exemplos de uso via Postman
 -   Simular um sistema real de gerenciamento de pets e usuários em clinica veterinaria

O sistema simula uma solução de gerenciamento de informações para uma clínica veterinária, aplicando conceitos e práticas utilizados no desenvolvimento de aplicações back-end.

---

## 👩🏾‍💻 Desenvolvido por

Sophia Almeida
