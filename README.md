# Ejecución del proyecto:

- Por línea de comandos: Ejecutar mvn spring-boot:run
- Desde un IDE: Lanzar la clase /main/java/com/ipr/ClientesCuentasMicroservicioApplication.java

# Ejecución de los tests:

- Por línea de comandos: Ejecutar mvn test
- Desde un IDE: Lanzar las clases de test creadas en /test/java/com/ipr/clientescuentasmicroservicios/web

# Endpoints disponibles:

- Los endpoints disponibles se pueden consultar en el swagger una vez desplegada la app: http://localhost:8080/swagger-ui/index.html
- GET: /clientes busca todos los clientes registrados
- GET: /clientes/{dni} busca un cliente por dni
- GET: /clientes/mayores-de-edad busca todos los clientes mayores de edad
- GET: /clientes/con-cuenta-superior-a/{cantidad} busca todos los clientes cuyo saldo total entre todas las cuentas sea superior a la cantidad indicada
- PUT: /cuentas/{idCuenta} Actualiza el dinero de una cuenta
- POST: /cuentas Crea una nueva cuenta para un usuario. En caso de no existir el usuario, se da de alta también.

# Peticiones de ejemplo:

- Dentro de /resources/postman he incluído una collección de Postman con peticiones de prueba a todos los Endpoint disponibles. Las peticiones guardadas esperan resultados OK, pero para probar la gestión de errores se pueden modificar los datos insertados.
