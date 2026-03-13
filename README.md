# Sistema de Cadastro de Alunos

Aplicação web desenvolvida com Spring Boot e Thymeleaf para realizar o gerenciamento de alunos.
O sistema permite cadastrar, visualizar, editar e excluir alunos através de uma interface web simples.

## Tecnologias

- Java 21
- Spring Boot
- Spring MVC
- Spring Data JPA
- Thymeleaf
- H2 Database
- Maven

## Como Executar

### Pré-requisitos

- Java 21 instalado
- Maven instalado (ou use o wrapper `./mvnw`)

### Executando

```bash
# Usando Maven Wrapper
./mvnw spring-boot:run

# Ou usando Maven instalado
mvn spring-boot:run
```

Após iniciar o projeto, abra o navegador e acesse: http://localhost:8080/alunos

## URLs Disponíveis

| URL                          | Método | Descrição                      |
|------------------------------|--------|--------------------------------|
| `/alunos`                    | GET    | Listar todas as tarefas        |
| `/alunos/novo`               | GET    | Formulário para nova tarefa    |
| `/alunos/salvar`             | POST   | Formulário para editar tarefa  |
| `/alunos/editar/{id}`        | GET    | Salvar tarefa (criar/atualizar)|
| `/alunos/deletar/{id}`       | GET    | Alternar status da tarefa      |

## Estrutura do Projeto

```
com.biopark.tarefas/
├── AlunosApplication.java    # Classe principal
├── controller/
│   └── AlunoController.java    # Controlador MVC
├── service/
│   └── AlunoService.java       # Regras de negócio
├── repository/
│   └── AlunoRepository.java    # Armazenamento em memória
└── model/
    └── Aluno.java              # Entidade Tarefa
```

## Funcionalidades

- Cadastro de novos alunos
- Listagem de alunos cadastrados
- Edição de dados de alunos
- Exclusão de alunos
- Validação de formulário
- Interface web com Thymeleaf
- Estilização utilizando CSS