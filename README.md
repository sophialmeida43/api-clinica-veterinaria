# 🐕 Sistema Clinica Veterinaria - Projeto final curso Back-end

Projeto final de back-end desenvolvido para o curso profissionalizante de Backend do Senai, com foco na criação de uma API REST para gerenciamento de pets e usuários (clientes e admin) em uma clinica veterinaria.

A aplicação implementa operações completas de CRUD para pets e usuários, com uso de DTOs, validações de dados, arquitetura em camadas e configuração de segurança via Spring Security.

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

O projeto segue uma arquitetura em camadas baseada no ecossistema Spring Boot, com separação clara de responsabilidades:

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

O projeto utiliza MariaDB para persistência de dados, com configuração via application.properties. A aplicação está protegida com Spring Security, exigindo autenticação HTTP Basic para acessar os endpoints.

### Credenciais de acesso (para desenvolvimento)
    
| Método | Endpoint                     |
|--------|------------------------------|
|Usuário | exemplo_user                 |
| Senha  | exemplo_senha                |

---

# 📦 Funcionalidades da API

  -  Cadastro de pets (nome, espécie, data de nascimento)
  -  Consulta de pets (geral e por ID)
  -  Atualização de pets
  -  Remoção de pets
  -  Cadastro de usuários (nome, perfil: CLIENTE ou ADMIN)
  -  Consulta de usuários (geral e por ID)
  -  Atualização de usuários
  -  Remoção de usuários

# 📌 Validações e Regras

A aplicação implementa validações para garantir a integridade dos dados, evitando registros com campos nulos, inconsistentes ou inválidos. O perfil de usuário é mapeado como enum para garantir apenas os valores permitidos.

---

# 🔧 Testes da API

Toda a API foi testada utilizando Postman, permitindo validação visual e funcional de todas as operações CRUD. Os endpoints foram documentados com exemplos de requisições e respostas.

---

# 🎯 Objetivos do Projeto

  -  Construir uma API REST com Spring Boot
  -  Aplicar arquitetura em camadas
  -  Praticar persistência com banco de dados relacional (MariaDB)
  -  Implementar segurança HTTP Basic via Spring Security
  -  Utilizar DTOs para melhor controle de dados
  -  Validar dados com anotações @Valid e tratamento de exceções
  -  Documentar a API com exemplos de uso via Postman
 -   Simular um sistema real de gerenciamento de pets e usuários em clinica veterinaria

---

## 👩🏾‍💻 Desenvolvido por

Sophia Almeida
