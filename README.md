# Setup

Orden: base de datos → backend → frontend.

| Parte | Carpeta | Dirección |
|---|---|---|
| Base de datos (MySQL) | — | `localhost:3306` |
| Backend (Spring Boot) | `DAWI_PF_RODRIGUEZ_KEVIN` | `http://localhost:8080/api/v1` |
| Frontend (Angular) | `DAWI_PF_FE_RODRIGUEZ_KEVIN` | `http://localhost:4200` |

## Requisitos

Java 21+, Node.js 22+ y Docker.

## 1. Base de datos

Si ya tienes el contenedor:

```bash
docker start mysql-semana2
```

Si no lo tienes, créalo (la primera vez):

```bash
docker run -d --name mysql-semana2 -p 3306:3306 \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=dawi_pf_rodriguez_kevin \
  -e MYSQL_USER=myuser \
  -e MYSQL_PASSWORD=secret \
  mysql:8
```

## 2. Backend

```bash
cd DAWI_PF_RODRIGUEZ_KEVIN
./mvnw spring-boot:run
```

Para comprobar, abre: `http://localhost:8080/api/v1/members`.

## 3. Frontend

En otra terminal:

```bash
cd DAWI_PF_FE_RODRIGUEZ_KEVIN
npm install
npm start
```

Abre `http://localhost:4200`

## Detener

`Ctrl+C` en las terminales del back y front, y `docker stop mysql-semana2` para la base de datos.

## Tests

```bash
cd DAWI_PF_RODRIGUEZ_KEVIN && ./mvnw verify
cd DAWI_PF_FE_RODRIGUEZ_KEVIN && npm test -- --watch=false
```
