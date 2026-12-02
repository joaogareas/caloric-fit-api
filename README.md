# Caloric Fit API

API REST para registrar treinos de alunos e simular a próxima carga de um exercício. Cada treino reúne exercícios com séries, repetições e carga em kg. A sugestão usa o registro de exercício indicado na requisição e a meta de repetições informada.

**Java 21 · Spring Boot 4.2.0 · Spring Web MVC · Spring Data JPA · H2 · Springdoc OpenAPI · Maven**

## Executar localmente

Com o JDK 21 instalado, clone o projeto e entre na pasta do repositório:

```bash
git clone https://github.com/joaogareas/caloric-fit-api.git
cd caloric-fit-api
```

**Windows (PowerShell)**

```powershell
.\mvnw.cmd spring-boot:run
```

**Git Bash, Linux ou macOS**

```bash
bash ./mvnw spring-boot:run
```

Com a aplicação rodando, abra o [Swagger UI](http://localhost:8081/swagger-ui.html) para experimentar as rotas. A especificação também está disponível em [OpenAPI JSON](http://localhost:8081/v3/api-docs).

## Demonstração da API

Com a aplicação aberta em outro terminal, execute os exemplos no Git Bash. Use os IDs retornados pela API, pois eles dependem dos registros existentes no banco.

**1. Cadastrar um aluno**

```bash
BASE_URL="http://localhost:8081"

curl -sS -w '\nHTTP %{http_code}\n' -X POST "$BASE_URL/alunos" \
  -H 'Content-Type: application/json' \
  -d '{"nome":"Marina Costa","email":"marina@example.com","pesoKg":67.5}'
```

O cadastro retorna `200 OK` com os dados e o `id` do aluno.

**2. Registrar um treino para o aluno**

```bash
read -r -p 'ID do aluno: ' ALUNO_ID

curl -sS -w '\nHTTP %{http_code}\n' -X POST "$BASE_URL/aluno/$ALUNO_ID/treinos" \
  -H 'Content-Type: application/json' \
  -d '{
    "nome": "Treino de costas",
    "data": "2026-11-28",
    "exercicios": [
      {
        "nomeExercicio": "Remada curvada",
        "tipo": "MUSCULACAO",
        "series": 3,
        "repeticoes": 8,
        "cargaKg": 80.0
      }
    ]
  }'
```

O cadastro retorna `201 Created`. Na resposta, use o `id` que está dentro de `exercicios` na próxima chamada.

**3. Consultar a próxima carga**

```bash
read -r -p 'ID do exercício: ' EXERCICIO_ID

curl -sS -w '\nHTTP %{http_code}\n' \
  "$BASE_URL/exercicios/$EXERCICIO_ID/progressao?repeticoesAlvo=8"
```

Resposta para o exercício registrado no exemplo:

```json
{
  "exercicio": "Remada curvada",
  "cargaAnterior": 80.0,
  "cargaSugerida": 84.0
}
```

Na mesma URL, altere `repeticoesAlvo` para `9`. A sugestão passa a ser `80.0` kg, pois o registro contém 8 repetições. A consulta calcula a sugestão sem alterar a carga cadastrada.

## Rotas disponíveis

| Método | Rota | Comportamento |
| --- | --- | --- |
| `POST` | `/alunos` | Cadastra um aluno. |
| `GET` | `/alunos` | Lista os alunos. |
| `GET` | `/alunos/{id}` | Consulta um aluno pelo ID. |
| `POST` | `/aluno/{alunoId}/treinos` | Registra um treino com exercícios para o aluno informado. |
| `GET` | `/aluno/{alunoId}/treinos/{id}` | Retorna uma lista de treinos, usando `{id}` como ID do aluno na implementação atual. |
| `GET` | `/exercicios/{exercicioTreinoId}/progressao` | Simula a próxima carga. Recebe `repeticoesAlvo` como parâmetro de consulta. |

O campo `tipo` aceita `MUSCULACAO`, `CARDIO` e `MOBILIDADE`.

## Código e persistência

- Os [controllers](src/main/java/com/areas/caloric_lift_api/controller) recebem as requisições HTTP. Os [services](src/main/java/com/areas/caloric_lift_api/service) implementam o cadastro e a regra de progressão. Os [repositories](src/main/java/com/areas/caloric_lift_api/repository) acessam os dados via Spring Data JPA.
- Cada `Treino` pertence a um `Aluno` e contém registros de `ExercicioTreino`. Ao salvar o treino, o JPA persiste os exercícios associados em cascata.
- O H2 grava no arquivo local `caloric-lift-db.mv.db`. Os registros continuam disponíveis após reiniciar a aplicação a partir da mesma pasta. O arquivo de dados fica fora do Git.
- Para inspecionar o banco em execução, abra o [console do H2](http://localhost:8081/h2-console), use a URL JDBC `jdbc:h2:file:./caloric-lift-db`, usuário `sa` e senha em branco.

## Verificação e próximos ajustes

O repositório inclui um teste de carregamento do contexto Spring. Execute `bash ./mvnw test` no Git Bash, Linux ou macOS, ou `.\mvnw.cmd test` no PowerShell.

- **Consulta de treinos:** alinhar a rota com o retorno da lista e usar `alunoId` como filtro.
- **Progressão:** corrigir o arredondamento para o múltiplo de `0,25 kg` mais próximo. Com 82 kg e a meta atingida, o aumento de 5% resulta em 86,1 kg antes do arredondamento. A fórmula atual retorna 88 kg e o resultado esperado é 86 kg.
- **Erros HTTP:** mapear a ausência de aluno ou exercício para `404 Not Found` e cobrir os cenários com testes.

Projeto de estudo desenvolvido a partir das aulas de Java e Spring Boot.
