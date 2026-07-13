
## 🧩 Projeto TASK SERVICE - Gerenciador de tarafas

<div align="justify">Este projeto é uma aplicação de gerenciamento de tarefas desenvolvida com frontend React, backend Spring framework e ElasticSearch em Java 17. Documentada com Swagger e ElasticSearch é containerizada com Docker Compose.</div>

### 🚀 Tecnologias e Ferramentas

- React (front-end)
- Spring Framework
- Linguagem Java 17
- Banco de Dados ElasticSearch, H2
- Containerização Docker + Docker Compose
- Swagger (Documentation)
- Testes JUnit 5, Mockito
- Build Maven

### 🔌 Functionality

Estados das tarefas:
   - <strong style="color: blue;">Azul</strong> - Concluidas
   - <strong style="color: yellow;">Amarela</strong> - faltam menos da metade do prazo previsto de conclusão
   - <strong style="color: red;">Vermelha</strong> - prazo vencido e tarefa não concluida

### 📁 Estrutura do Projeto

```
TaskService
├── src/
│ ├── main/
│ │ ├── java/com/example/
│ │ │ └── taskservice/
│ │ │   ├── config/
│ │ │   │ └── OpenApiConfig
│ │ │   ├── controller/
│ │ │   │ └── TaskController
│ │ │   ├── model/
│ │ │   │ └── TaskDocument
│ │ │   ├── repository/
│ │ │   │ └── TaskElasticSearchRepository
│ │ │   └── TaskServiceApplication.java     
│ │ └── resources/
│ │   └── application.yml 
│ ├── task-manager-frontend/
│ │ ├── node_modules/
│ │ ├── public/
│ │ ├── src/
│ │ │ ├── App.css
│ │ │ └── App.js
│ │ ├── .gitignore
│ │ └── package.json     
│ ├── docker-compose.yml
│ └── test
│   └── java/com/example/
│     └── taskservice/
│       ├── config/
│       │ └── TestControllerConfig.java
│       ├── controller/
│       │ └── TestTaskController.java
│       ├── model/
│       │ └── Task.java
│       ├── repository/
│       │ └── TaskRepository.java
│       ├── SimpleReactApplicationTests.java
│       └── TaskControllerTest.java     
├── .gitignore
├── mvnw 
├── mvnw.cmd 
├── pom.xml
└── README.md
````

### 🛠️ Configurações:
```
$> mvn test
```

### React:
```
$> npx create-react-app task-manager-frontend
```
- Implement the App.js

### ElasticSearch:

```
$> ./src/docker-compose up -d
```
or
```
$> ./src/docker-compose down
```

### Browser:

http://localhost:9200/

### Result:
{
"name" : "040104e14642",
"cluster_name" : "docker-cluster",
"cluster_uuid" : "Y4b29452ShuVqQMuYx8n5w",
"version" : {
"number" : "8.15.0",
"build_flavor" : "default",
"build_type" : "docker",
"build_hash" : "1a77947f34deddb41af25e6f0ddb8e830159c179",
"build_date" : "2024-08-05T10:05:34.233336849Z",
"build_snapshot" : false,
"lucene_version" : "9.11.1",
"minimum_wire_compatibility_version" : "7.17.0",
"minimum_index_compatibility_version" : "7.0.0"
},
"tagline" : "You Know, for Search"
}

### Test the Application:
```
$> ./mvnw test
```
### Run the Application:
```
$> ./mvnw spring-boot:run
```
### Start React:
```
$> ./src/task-manager-frontend/src/npm start
```
### Swagger:

 UI: http://localhost:8080/swagger-ui.html

 Raw OpenAPI JSON: http://localhost:8080/v3/api-docs

### Access the Application:

http://localhost:3000/

### 🔍 Basic curl commands for your “tasks” index
While the ElasticSearch container is running:

1. Check cluster health
   ```
   curl -X GET "http://localhost:9200/_cluster/health?pretty"
   ```
2. List all indices
   ```
   curl -X GET "http://localhost:9200/_cat/indices?v"
   ```
   You should see the tasks index listed.


3. Retrieve all tasks (first 10 by default)
   ```
   curl -X GET "http://localhost:9200/tasks/_search?pretty"
   ```
   The tasks will appear inside the hits.hits array, each with _id and _source (the actual document fields: title, description, completed).


4. Search with a match query (example: tasks containing “docker” in title)
   ```
   curl -X GET "http://localhost:9200/tasks/_search?pretty" -H 'Content-Type: application/json' -d'
   {
   "query": {
   "match": {
   "title": "docker"
   }
   }
   }'
   ```
5. Get a specific task by its ID
   ```
   curl -X GET "http://localhost:9200/tasks/_doc/<TASK_ID>?pretty"
   ```
   Replace <TASK_ID> with an ID you obtained from the search results (the _id field).


6. Count how many tasks exist
   ```
   curl -X GET "http://localhost:9200/tasks/_count?pretty"
   ```
7. Delete the entire index (and all tasks)
   ```
   curl -X DELETE "http://localhost:9200/tasks?pretty"
   ```
### 📋 Tip: install jq for nicer output
If you have jq installed, pipe the JSON output for colourful formatting:
```
curl -s "http://localhost:9200/tasks/_search"  "http://localhost:9200/tasks/_search" | jq .
```
### 👥 Contribuição

Sinta-se à vontade para usar este projeto como base para estudos ou extensões.

### 📜 Licença

Este projeto é de uso livre para fins educacionais.