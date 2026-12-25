# Dev Rarity

A daily game for developers. You get a prompt like "Name a database" and try to give a correct answer that few other people would think of. The rarer the answer, the higher the score.

I'm still building this. So far the Angular app, the Spring Boot API and the Postgres database all run locally. The game itself comes next.

## Built with

- Angular
- Spring Boot (Java 25)
- PostgreSQL

## Running it

You'll need Node 24.15+, Java 25 and Docker.

Open Docker, then start the API. It starts the database for you.

```
cd api
./mvnw spring-boot:run
```

In a second terminal:

```
cd web
npm install
npm start
```

Then go to http://localhost:4200.

## Still to do

- Daily prompts and scoring
- Rarity scores based on public data and real answers
- Deploy to AWS
