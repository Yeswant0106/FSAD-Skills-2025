# Full-stack development labs

[![Full-stack lab builds](https://github.com/Yeswant0106/java-fullstack-development/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Yeswant0106/java-fullstack-development/actions/workflows/ci.yml)

Java coursework covering Hibernate, Spring and REST APIs with React integration and deployment exercises.

## Lab index

- [Skill 01 Git](Skill-01-Git/)
- [Skill 02 Hibernate CRUD](Skill-02-Hibernate-CRUD/)
- [Skill 03 HQL](Skill-03-HQL/)
- [Skill 04 Spring DI](Skill-04-Spring-DI/)
- [Skill 05 Autowiring](Skill-05-Autowiring/)
- [Skill 06 Spring MVC](Skill-06-Spring-MVC/)
- [Skill 07 RestAPI](Skill-07-RestAPI/)
- [Skill 08 SpringBoot](Skill-08-SpringBoot/)
- [Skill 09 Global Exception Handling](Skill-09-Global-Exception-Handling/)
- [Skill 10 ReactManagement](Skill-10-ReactManagement/)
- [Skill 11 ReactAPIIntegration](Skill-11-ReactAPIIntegration/)
- [Skill 12 FullStackCRUD](Skill-12-FullStackCRUD/)
- [Skill 13 FullStack Deployment](Skill-13-FullStack-Deployment/)
- [Skill 14 SpringRouting](Skill-14-SpringRouting/)
- [Skill 15 JWT Auth](Skill-15-JWT-Auth/)
- [Skill 16 Swagger](Skill-16-Swagger/)

## Start with the product API

Open Skill-08-SpringBoot and review its Maven configuration. Set SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and DB_PASSWORD for a local database. Run the following with Maven and a compatible JDK.

~~~sh
cd Skill-08-SpringBoot
mvn spring-boot:run
~~~

Use GET /products/sorted to inspect the sorted product list. The Hibernate labs also read DB_PASSWORD from the environment.


## Local authentication labs

- Skill 13 uses Create React App. Set REACT_APP_API_URL before building to override the default student API at http://localhost:8080/students.
- Skill 14 hashes new passwords with BCrypt. Recreate disposable accounts in a fresh local database before signing in. Old plain-text entries are incompatible. This routing demo does not enforce production session or profile access controls.
- Skill 15 requires JWT_SECRET_BASE64 at startup. Generate 32 random bytes with a secure generator, encode them as Base64 and supply the value through your local environment or secret manager. Keep it out of Git. Existing tokens need to be reissued.
