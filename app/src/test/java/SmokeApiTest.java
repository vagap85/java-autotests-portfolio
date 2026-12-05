import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;

class SmokeApiTest {
    @Test
    void healthCheck() {
        given()
            .baseUri("https://restful-booker.herokuapp.com")
        .when()
            .get("/ping")
        .then()
            .statusCode(201); // Этот эндпоинт возвращает 201, если API жив
    }
}