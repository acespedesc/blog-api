Blog API – Solución de Evaluación Técnica
autor: Alvaro Rodrigo Cespedes Cuyabe
fecha entrega: 29/11/2025

Esta es una API REST desarrollada en Java + Spring Boot, diseñada para gestionar Blogs, Autores y Comentarios cumpliendo todos los requisitos de la evaluación técnica:

        - Crear autores
        - Crear blogs
        - Actualizar blogs manteniendo histórico
        - Registrar comentarios con puntaje
        - Consultar blogs individualmente o listarlos
        - Mostrar resumen de puntuaciones (mínimo / máximo / promedio)
        - Manejar errores (negocio y sistema)
        - Sin requerir instalación de BD ni software externo
        - La persistencia se realiza en memoria, usando Listas y repositorios JPA con H2 en modo local sin configuración adicional.

1. Tecnologías, Frameworks y Estrategia Utilizada

    Backend
        - Java 17        
        - Spring Boot 3
        - Spring Web → Controladores REST        
        - Spring Data JPA + H2 (sin instalación necesaria)        
        - Lombok para reducir código repetitivo     
        - ModelMapper manual mediante métodos DTO <-> Entity
        - Manejo de errores personalizado con excepciones propias
        
    Pruebas
        - JUnit 5 Mockito
        Se implementaron pruebas unitarias para servicios de Blogs y Comentarios, validando reglas de negocio.

    Contenedor (Opcional)
        - Dockerfile incluido para ejecutar la API sin entorno de desarrollo.

2. Ejecución del proyecto
    Opción 1: Ejecutar con Maven
    mvn spring-boot:run

    Opción 2: Ejecutar JAR
    java -jar target/blog-api.jar

3. Ejecutar con Docker (Opcional)
    Crear imagen
    docker build -t blog-api .

    Ejecutar contenedor
    docker run -p 8080:8080 blog-api

    La API estará disponible en: http://localhost:8080

4. Endpoints Principales
        Recurso	Método	URL
        Crear autor	        POST /api/autores
        Listar autores	    GET	 /api/autores
        Obtener autor por id	GET	 /api/autores/{id}
        Crear blog	        POST /api/blogs
        Actualizar blog	    PUT	 /api/blogs/{id}
        Consultar blog	    GET	 /api/blogs/{id}
        Listar blogs	        GET	 /api/blogs
        Agregar comentario	POST /api/comentarios/blog/{blogId}
        Listar comentarios	GET	 /api/comentarios/blog/{blogId}
        Obtener comentario	GET	 /api/comentarios/blog/{blogId}/{commentId}

5. Pruebas realizadas (Autenticables por los evaluadores)
    A continuación se incluye un conjunto completo de pruebas manuales realizadas con Postman/Insomnia.
    Estas permiten validar rápidamente que la API funciona correctamente.

 5.1 PRUEBAS DE AUTORES
    Crear Autor 1

        POST → http://localhost:8080/api/autores
        
        {
        "nombres": "Alvaro",
        "apellidoPaterno": "Perez",
        "apellidoMaterno": "Gomez",
        "fechaNacimiento": "1990-05-12",
        "paisResidencia": "Perú",
        "correo": "alvaro@example.com"
        }

    Crear Autor 2
        {
        "nombres": "María",
        "apellidoPaterno": "López",
        "apellidoMaterno": "Torres",
        "fechaNacimiento": "1985-09-20",
        "paisResidencia": "Chile",
        "correo": "maria.lopez@example.com"
        }
        
    Listar todos los autores
        
        GET → http://localhost:8080/api/autores
        
        Devuelve:
        
        [
        { ... "nombres": "María" },
        { ... "nombres": "Alvaro" },
        { ... "nombres": "Juan" }
        ]
        
        ✔ Obtener autor por ID
        
        GET → http://localhost:8080/api/autores/0b46959d-a47c-4590-99f4-fc3da0fb751b

 5.2 PRUEBAS DE BLOGS
    Crear Blog (María)
        {
        "authorId": "33d6da34-db90-40e2-a36b-8c0258739d31",
        "titulo": "Recetas saludables",
        "tema": "Cocina",
        "contenido": "En este blog comparto recetas fáciles y saludables.",
        "periodicidad": "SEMANAL",
        "permiteComentarios": true
        }
        
    Crear Blog (Alvaro)
        {
        "authorId": "daafe182-6b9d-4a26-863c-de75debbd628",
        "titulo": "Mi primer blog",
        "tema": "Programación",
        "contenido": "Este es el contenido de mi blog",
        "periodicidad": "SEMANAL",
        "permiteComentarios": true
        }
        
    Crear Blog (Juan)
        {
        "authorId": "0b46959d-a47c-4590-99f4-fc3da0fb751b",
        "titulo": "Blog sobre elaboracón de masitas",
        "tema": "Reposteria",
        "contenido": "Contenido de repostería",
        "periodicidad": "MENSUAL",
        "permiteComentarios": true
        }
        
    Listar todos los blogs        
        GET → http://localhost:8080/api/blogs
        Devuelve 3 blogs correctamente.
        
    Consultar blog por ID        
        GET →
        http://localhost:8080/api/blogs/c3f221eb-9566-4364-a6a5-9ca75b84017d
        
    Actualizar blog        
        PUT → http://localhost:8080/api/blogs/1478cf4c-14dd-49ef-be3d-c6766f5e784e
        
        {
        "titulo": "Recetas saludables - edición especial",
        "tema": "Cocina y nutrición",
        "contenido": "Nuevas recetas y consejos.",
        "periodicidad": "DIARIA",
        "permiteComentarios": true
        }
        
        
    Respuesta actualizada correctamente.

 5.3 PRUEBAS DE COMENTARIOS
    Agregar comentario 1
        POST → http://localhost:8080/api/comentarios/blog/1478cf4c-14dd-49ef-be3d-c6766f5e784e
        
        {
        "nombre": "Juan",
        "correo": "juan@example.com",
        "pais": "Perú",
        "contenido": "Muy buen blog!",
        "puntuacion": 8
        }
        
    Agregar comentario 2
        {
        "nombre": "Carlos",
        "correo": "carlos@example.com",
        "pais": "Chile",
        "contenido": "Excelente blog!",
        "puntuacion": 9
        }
        
    Listar comentarios del blog        
        GET →
        http://localhost:8080/api/comentarios/blog/1478cf4c-14dd-49ef-be3d-c6766f5e784e
        
        Devuelve 2 comentarios con puntaje.
        
    Obtener comentario por ID        
        GET →
        http://localhost:8080/api/comentarios/blog/1478cf4c-14dd-49ef-be3d-c6766f5e784e/5e16f89e-556c-459f-8eda-e9eb3ea2c2ce

6. Pruebas Unitarias
    Se desarrollaron pruebas unitarias para:
    
        - BlogServiceImplTest
        - CommentServiceImplTest
    
    Validan:    
        - Creación de blogs
        - Manejo de autores inexistentes
        - Comentarios prohibidos
        - Rangos de puntuación
        - Excepciones de negocio
    
    Las pruebas se ejecutan con:
    
    mvn test

7. Manejo de Errores
    La API implementa excepciones personalizadas:

        ResourceNotFoundException con:        
            - Autor inexistente            
            - Blog inexistente            
            - Comentario inexistente
            
        BadRequestException con:        
            - Comentarios no permitidos        
            - Puntuación fuera de rango        
            - Datos inválidos

