# 🎬 API Filmes

API REST desenvolvida com Spring Boot para gerenciamento de filmes, permitindo cadastrar, listar, atualizar, excluir e realizar consultas por diferentes critérios.

## 🚀 Tecnologias Utilizadas

* Java 17+
* Spring Boot
* Spring Data JPA
* Hibernate
* Maven
* Banco de Dados H2/MySQL
* Jakarta Validation

---

## 📋 Funcionalidades

### Filmes

* ✅ Cadastrar filme
* ✅ Listar todos os filmes
* ✅ Buscar filme por ID
* ✅ Atualizar filme
* ✅ Excluir filme
* ✅ Buscar filmes por título
* ✅ Filtrar filmes por gênero
* ✅ Filtrar filmes por ano de lançamento
* ✅ Filtrar filmes por nota mínima do IMDb

---

## 📂 Estrutura do Projeto

```text
src/main/java
│
├── controller
│   └── MovieController.java
│
├── service
│   └── MovieService.java
│
├── repository
│   └── MovieRepository.java
│
├── model
│   └── Movie.java
│
└── dto
    ├── MovieRequestDTO.java
    └── MovieResponseDTO.java
```

---

## 🎥 Modelo de Filme

| Campo       | Tipo    |
| ----------- | ------- |
| id          | Long    |
| title       | String  |
| synopsis    | String  |
| genre       | String  |
| releaseYear | Integer |
| director    | String  |
| duration    | Integer |
| imdbRating  | Double  |
| posterUrl   | String  |

---

## 🔗 Endpoints

### Listar todos os filmes

```http
GET /api/movies
```

### Buscar filme por ID

```http
GET /api/movies/{id}
```

### Cadastrar filme

```http
POST /api/movies
```

### Atualizar filme

```http
PUT /api/movies/{id}
```

### Excluir filme

```http
DELETE /api/movies/{id}
```

### Buscar por título

```http
GET /api/movies/search?title=inter
```

### Buscar por gênero

```http
GET /api/movies/genre/Ficção Científica
```

### Buscar por ano

```http
GET /api/movies/year/2014
```

### Buscar por nota mínima

```http
GET /api/movies/rating?min=8.0
```

#### Exemplo de Requisição

```json
{
  "title": "Interestelar",
  "synopsis": "Uma equipe de exploradores viaja através de um buraco de minhoca no espaço.",
  "genre": "Ficção Científica",
  "releaseYear": 2014,
  "director": "Christopher Nolan",
  "duration": 169,
  "imdbRating": 8.7,
  "posterUrl": "https://exemplo.com/poster.jpg"
}
```

---

## ▶️ Como Executar

### Clonar o projeto

```bash
git clone https://github.com/seu-usuario/api-filmes.git
```

### Entrar na pasta

```bash
cd api-filmes
```

### Executar

```bash
mvn spring-boot:run
```

A aplicação será iniciada em:

```text
http://localhost:8080
```

---

## 🧪 Testando com Postman

Após iniciar a aplicação, utilize o Postman para consumir os endpoints da API.

Exemplo:

```http
POST http://localhost:8080/api/movies
```

Com o JSON de exemplo informado anteriormente.

---

