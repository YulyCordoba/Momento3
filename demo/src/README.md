# README – PROYECTO MOMENTO 3

## 1. ¿De qué trata el proyecto?

Este proyecto es una API hecha con Spring Boot que simula el funcionamiento básico de una tienda. Se manejan usuarios, clientes, administradores, productos y pedidos.

La idea es poder guardar información en una base de datos usando JPA y Hibernate. También se trabajó con herencia, donde Usuario es la clase principal y de ahí salen Cliente y Administrador.

Se está usando una base de datos H2 en memoria, lo que significa que se crea sola cuando se ejecuta el proyecto y se borra cuando se apaga.


## 2. Cómo configurar la base de datos

No hace falta instalar nada, ya está todo configurado en el proyecto.

En el archivo application.properties ya viene listo:

spring.datasource.url=jdbc:h2:mem:testdb  
spring.datasource.driverClassName=org.h2.Driver  
spring.datasource.username=sa  
spring.datasource.password=  

spring.h2.console.enabled=true  
spring.h2.console.path=/h2-console  

spring.jpa.hibernate.ddl-auto=update  
spring.jpa.show-sql=true  

Para entrar a la base de datos se usa:

http://localhost:8080/h2-console

Datos de acceso:
- JDBC URL: jdbc:h2:mem:testdb  
- Usuario: sa  
- Contraseña: (vacía)


## 3. Cómo correr el proyecto

Se ejecuta desde la raíz del proyecto con:
mvnw.cmd spring-boot:run (Windows)

Luego se abre en el navegador:

http://localhost:8080



## 4. Manual para desarrollador frontend

Aquí se explica cómo se conectaría un frontend con este backend.

### Estructura del sistema

Las clases principales son:

- Usuario (base del sistema)
- Cliente (hereda de Usuario)
- Administrador (hereda de Usuario)
- Producto (datos de la tienda)
- Pedido (relación entre clientes y productos)


### Datos que se envían desde el frontend

Cliente:
- nombre
- apellido
- email
- telefono
- direccion
- contrasena
- tipoCliente

Administrador:
- nombre
- apellido
- email
- telefono
- direccion
- contrasena
- rol

Producto:
- nombre
- descripcion
- precio
- categoria
- stock

Pedido:
- direccionEnvio
- estado
- cliente (id)
- productos (lista de ids)


### Flujo básico

- Crear cliente → POST /clientes  
- Crear productos → POST /productos  
- Crear pedido → POST /pedidos  
- Consultar pedido → GET /pedidos/{id}  
- Actualizar pedido → PUT /pedidos/{id}



### Validaciones del sistema

El backend ya valida algunos datos automáticamente:

- Email debe contener @  
- Contraseña mínimo 8 caracteres  
- Precio mayor a 0  
- Stock no puede ser negativo  
- Campos obligatorios no pueden estar vacíos  


## 5. Tecnologías usadas

- Java  
- Spring Boot  
- JPA / Hibernate  
- H2 Database  
- Maven  


## 6. Documento de Integración Conceptual

En este proyecto todo está conectado entre el frontend, backend y la base de datos.

El backend es el encargado de manejar toda la lógica del sistema. Ahí están las entidades como Cliente, Producto y Pedido, que representan la información principal.

Las relaciones entre las entidades ayudan a organizar los datos. Por ejemplo, un cliente puede tener varios pedidos y un pedido puede tener varios productos.

El frontend en este caso es el menú por consola (MenuConsola), donde el usuario ingresa los datos. Esa información luego pasa al backend, después a los servicios y finalmente se guarda en la base de datos.

El flujo del sistema es:

- El usuario ingresa datos en consola  
- El sistema envía los datos a los servicios  
- Los servicios manejan la lógica  
- Los repositorios guardan la información en la base de datos  

En general, todo el sistema funciona conectado para que la información viaje desde el usuario hasta la base de datos de forma ordenada.