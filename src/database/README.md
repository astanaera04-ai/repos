# Database

| Folder | What is inside |
|---|---|
| [jdbc_pet_repository](jdbc_pet_repository) | CRUD for pets with **JDBC and PostgreSQL**: a `DBConnection` helper, a `PetRepository` class and a console demo. The PostgreSQL driver jar is included. |

Set the connection before running:

```bash
export DB_URL=jdbc:postgresql://localhost:5432/mar DB_USER=postgres DB_PASSWORD=your_password
javac -d out -cp src/database/jdbc_pet_repository/postgresql-42.7.7.jar -sourcepath src src/database/jdbc_pet_repository/*.java
java -cp out:src/database/jdbc_pet_repository/postgresql-42.7.7.jar database.jdbc_pet_repository.Main
```
