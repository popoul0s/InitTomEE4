# JakartaFirst - JSF CRUD (TomEE + PostgreSQL)

This project is a simple JSF CRUD for a BMW catalog using Jakarta EE, TomEE, and PostgreSQL.

## Datasource (TomEE)

Add this to `tomee.xml` (for example in `$TOMEE_HOME/conf/tomee.xml`):

```xml
<Resource id="jdbc/CarDS" type="DataSource">
    JdbcDriver org.postgresql.Driver
    JdbcUrl jdbc:postgresql://localhost:5432/bmw_catalog
    UserName postgres
    Password postgres
</Resource>
```

## Database

Create the database and table:

```sql
create database bmw_catalog;
```

Then run `src/main/resources/db/schema.sql` in that database.

## Build

```bash
mvn clean package
```

Deploy the generated WAR from `target/JakartaFirst.war` to TomEE.
