package pe.edu.pruebas;

import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class MicroserviceTest {

    //Prueba GET - Consultar usuario
    @Test
    public void testGetUser() {

        given()
        .when()
            .get("https://jsonplaceholder.typicode.com/users/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("username", notNullValue());
    }

    //Prueba POST - Crear recurso
    @Test
    public void testCreatePost() {

        String body = "{ \"title\": \"Test Post\", \"body\": \"Probando microservicio\", \"userId\": 1 }";

        given()
            .header("Content-Type","application/json")
            .body(body)
        .when()
            .post("https://jsonplaceholder.typicode.com/posts")
        .then()
            .statusCode(201)
            .body("id", notNullValue());
    }

    //Prueba de error - Endpoint incorrecto
    @Test
    public void testErrorEndpoint() {

        given()
        .when()
            .get("https://jsonplaceholder.typicode.com/usuarios/999")
        .then()
            .statusCode(404);
    }
}