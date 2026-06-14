# Todo API con Spring Boot

API REST para gestionar tareas (`Tarea`) desarrollada con Java, Spring Boot, JPA/Hibernate y Maven.

Incluye:
- CRUD completo de tareas.
- Persistencia local con H2.
- Configuracion opcional para PostgreSQL.
- Validaciones con Jakarta Validation.
- Pruebas con JUnit, Mockito y MockMvc.
- Empaquetado como JAR ejecutable de Spring Boot.
- Pipeline CI/CD con GitHub Actions.

---

## 1. Como saber que esta funcionando

La forma mas directa es ejecutar el build completo:

```powershell
mvn clean package
```

Si todo esta bien, al final debes ver:

```text
BUILD SUCCESS
```

Ese comando confirma tres cosas:
- El proyecto compila correctamente.
- Las pruebas se ejecutan correctamente.
- Se genera el archivo JAR ejecutable.

El JAR debe quedar en:

```text
target/todo-api-0.0.1-SNAPSHOT.jar
```

Tambien puedes ejecutar solo las pruebas:

```powershell
mvn test
```

Y puedes arrancar la API localmente con:

```powershell
mvn spring-boot:run
```

O usando directamente el JAR:

```powershell
java -jar target\todo-api-0.0.1-SNAPSHOT.jar
```

Cuando la aplicacion este arriba, abre o prueba:

```text
http://localhost:8080/api/tareas
```

Desde PowerShell puedes verificar el endpoint asi:

```powershell
Invoke-RestMethod http://localhost:8080/api/tareas
```

Si responde una lista vacia (`[]`) o una lista de tareas, la API esta funcionando.

---

## 2. Cambios recientes para corregir el build

Se corrigio el `pom.xml` para que Maven pueda resolver correctamente Spring Boot y para que los tests funcionen con Java 25.

Cambios aplicados:
- Se fijo la version del parent de Spring Boot directamente en `3.1.6`.
- Se elimino el uso de `${spring.boot.version}` dentro del `<parent>`, porque Maven resuelve el parent antes de leer propiedades del mismo POM.
- Se configuro `maven-compiler-plugin` en version `3.14.1`.
- Se mantuvo la compilacion objetivo en Java 17 usando `<release>${java.version}</release>`.
- Se desactivo el module path con `<useModulePath>false</useModulePath>` porque el proyecto no usa `module-info.java`.
- Se configuro `maven-surefire-plugin` con `-Dnet.bytebuddy.experimental=true` para que Mockito/Byte Buddy pueda ejecutar pruebas usando Java 25.

Nota: el proyecto compila para Java 17, pero en esta maquina se esta ejecutando Maven con Java 25. Por eso fue necesario el ajuste de Byte Buddy para las pruebas.

---

## 3. Requisitos

- Java 17 o superior.
- Maven 3.6 o superior.

Versiones verificadas:

```text
Apache Maven 3.9.16
Java 25.0.2
Spring Boot 3.1.6
```

---

## 4. Endpoints principales

Base URL local:

```text
http://localhost:8080/api/tareas
```

Endpoints:
- `GET /api/tareas`: listar tareas.
- `GET /api/tareas/{id}`: obtener una tarea por id.
- `POST /api/tareas`: crear una tarea.
- `PUT /api/tareas/{id}`: actualizar una tarea.
- `DELETE /api/tareas/{id}`: eliminar una tarea.

Ejemplo para crear una tarea con PowerShell:

```powershell
Invoke-RestMethod `
  -Uri http://localhost:8080/api/tareas `
  -Method Post `
  -ContentType "application/json" `
  -Body '{"titulo":"Estudiar Spring Boot","descripcion":"Probar la API","completada":false}'
```

Ejemplo para listar tareas:

```powershell
Invoke-RestMethod http://localhost:8080/api/tareas
```

---

## 5. Estructura del proyecto

```text
todo-api/
  src/main/java/com/example/todoapi/
    controller/
      TareaController.java
    entity/
      Tarea.java
    exception/
      GlobalExceptionHandler.java
      ResourceNotFoundException.java
    repository/
      TareaRepository.java
    service/
      TareaService.java
    TodoApiApplication.java
  src/main/resources/
    application.properties
  src/test/java/com/example/todoapi/
    controller/
      TareaControllerTest.java
    service/
      TareaServiceTest.java
  .github/workflows/
    ci-cd.yml
  pom.xml
  README.md
```

---

## 6. Base de datos local

Por defecto el proyecto usa H2 en memoria para desarrollo local.

Configuracion actual:

```properties
spring.datasource.url=jdbc:h2:mem:todo_db;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.H2Dialect
```

Ejemplo de configuracion para PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/todo_db
spring.datasource.username=usuario
spring.datasource.password=contra
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

---

## 7. Arquitectura del codigo

- `Tarea.java`: entidad JPA que representa la tabla `tareas`.
- `TareaRepository.java`: repositorio que extiende `JpaRepository`.
- `TareaService.java`: logica de negocio.
- `TareaController.java`: endpoints REST.
- `GlobalExceptionHandler.java`: manejo centralizado de errores.
- `ResourceNotFoundException.java`: excepcion para recursos no encontrados.

---

## 8. Pruebas

Ejecutar todas las pruebas:

```powershell
mvn test
```

Pruebas incluidas:
- `TareaServiceTest.java`: valida la logica del servicio y el caso de tarea inexistente.
- `TareaControllerTest.java`: valida el endpoint `GET /api/tareas` con `MockMvc`.

---

## 9. Comandos utiles

Compilar, probar y empaquetar:

```powershell
mvn clean package
```

Ejecutar pruebas:

```powershell
mvn test
```

Arrancar la app con Maven:

```powershell
mvn spring-boot:run
```

Arrancar la app con el JAR:

```powershell
java -jar target\todo-api-0.0.1-SNAPSHOT.jar
```

---

## 10. Prueba completa de endpoints (CRUD)

Script validado en PowerShell para probar toda la API secuencialmente. Asume que la app ya esta corriendo en `http://localhost:8080`.

```powershell
$base = 'http://localhost:8080/api/tareas'

$payloads = @(
    @{ titulo = 'Tarea 1 - Estudiar Spring Boot'; descripcion = 'Creada para probar POST 1'; completada = $false },
    @{ titulo = 'Tarea 2 - Probar README'; descripcion = 'Creada para probar POST 2'; completada = $false },
    @{ titulo = 'Tarea 3 - Revisar endpoints'; descripcion = 'Creada para probar POST 3'; completada = $true }
)

$created = @()

Write-Output '=== 3 POST /api/tareas ==='
foreach ($payload in $payloads) {
    $json = $payload | ConvertTo-Json -Compress
    $task = Invoke-RestMethod -Uri $base -Method Post -ContentType 'application/json' -Body $json
    $created += $task
    Write-Output ("POST -> id={0}: '{1}'" -f $task.id, $task.titulo)
}

Write-Output ''
Write-Output '=== 3 GET /api/tareas/{id} ==='
foreach ($task in $created) {
    $found = Invoke-RestMethod -Uri "$base/$($task.id)"
    Write-Output ("GET -> id={0}: '{1}', desc='{2}'" -f $found.id, $found.titulo, $found.descripcion)
}

Write-Output ''
Write-Output '=== 3 PUT /api/tareas/{id} ==='
$updated = @()
foreach ($task in $created) {
    $body = @{
        titulo = "$($task.titulo) - actualizada"
        descripcion = "$($task.descripcion) - cambio visto"
        completada = -not [bool]$task.completada
    } | ConvertTo-Json -Compress
    $result = Invoke-RestMethod -Uri "$base/$($task.id)" -Method Put -ContentType 'application/json' -Body $body
    $updated += $result
    Write-Output ("PUT -> id={0}: '{1}', completada={2}" -f $result.id, $result.titulo, $result.completada)
}

Write-Output ''
Write-Output '=== 3 GET verificacion post-PUT ==='
foreach ($task in $updated) {
    $found = Invoke-RestMethod -Uri "$base/$($task.id)"
    Write-Output ("VERIF -> id={0}: '{1}', completada={2}" -f $found.id, $found.titulo, $found.completada)
}

Write-Output ''
Write-Output '=== GET lista completa ==='
$list = Invoke-RestMethod -Uri $base
Write-Output ("total={0}" -f $list.Count)
$list | ForEach-Object { Write-Output ("- id={0}: '{1}'" -f $_.id, $_.titulo) }

Write-Output ''
Write-Output '=== 3 DELETE /api/tareas/{id} ==='
foreach ($task in $updated) {
    Invoke-RestMethod -Uri "$base/$($task.id)" -Method Delete | Out-Null
    Write-Output ("DELETE -> id={0}" -f $task.id)
}

Write-Output ''
Write-Output '=== GET lista final ==='
$final = Invoke-RestMethod -Uri $base
Write-Output ("total={0}" -f $final.Count)
```

Resultados esperados:
- Los `POST` devuelven las tareas con IDs autoincrementales.
- Los `GET` por id retornan los mismos datos creados/actualizados.
- Los `PUT` confirman los cambios en una segunda consulta `GET`.
- Los `DELETE` retornan 204 y la lista final queda vacia.

---

## 11. CI/CD con GitHub Actions

El pipeline esta definido en:

```text
.github/workflows/ci-cd.yml
```

Etapas principales:
1. `build`: compila el proyecto.
2. `static-analysis`: ejecuta analisis estatico.
3. `test`: ejecuta pruebas.
4. `packing`: empaqueta el JAR.
5. `deploy`: despliega en EC2.

Secretos esperados en GitHub:
- `AWS_PRIVATE_KEY`: clave privada SSH para EC2.
- `AWS_HOST`: IP o DNS de la instancia EC2.
- `SONAR_TOKEN`: token de SonarQube, si aplica.
- `SONAR_HOST_URL`: URL de SonarQube, si aplica.

---

## 12. Notas importantes

- El proyecto esta listo para desarrollo local con H2.
- Si usas Java 25, manten la configuracion de Surefire con `-Dnet.bytebuddy.experimental=true` para evitar errores de Mockito/Byte Buddy durante las pruebas.#   I n t e g r a c i - n - y - d e s p l i e g u e - c o n t i n u o  
 