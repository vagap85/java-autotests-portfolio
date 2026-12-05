package api;

import api.models.Booking;
import api.models.BookingDates;
import api.models.BookingResponse;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

@Epic("API Tests")
@Feature("Booking Management")
class BookingTest {

    private final String BASE_URL = "https://restful-booker.herokuapp.com";

    @Test
    @Story("Create a new booking")
    @DisplayName("Создание бронирования возвращает корректные данные")
    void createBookingTest() {
        BookingDates dates = new BookingDates("2024-01-01", "2024-01-05");
        Booking requestBody = Booking.builder()
                .firstname("Jim").lastname("Brown")
                .totalprice(111).depositpaid(true)
                .bookingdates(dates).additionalneeds("Breakfast")
                .build();

        BookingResponse response = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(requestBody)
            .when()
                .post("/booking")
            .then()
                .statusCode(200)
                .extract().as(BookingResponse.class);

        assertThat(response.getBookingid()).isPositive();
        assertThat(response.getBooking().getFirstname()).isEqualTo("Jim");
        assertThat(response.getBooking().getLastname()).isEqualTo("Brown");
        assertThat(response.getBooking().getBookingdates().getCheckin()).isEqualTo("2024-01-01");
    }

    @Test
    @Story("Update booking without auth")
    @DisplayName("Обновление без токена возвращает 403")
    void updateBookingWithoutAuth_shouldReturn403() {
        BookingDates dates = new BookingDates("2024-01-01", "2024-01-05");
        Booking requestBody = Booking.builder()
                .firstname("Jim").lastname("Brown")
                .totalprice(111).depositpaid(true)
                .bookingdates(dates).build();

        int bookingId = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(requestBody)
            .when()
                .post("/booking")
            .then()
                .statusCode(200)
                .extract().path("bookingid");

        given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(requestBody)
            .when()
                .put("/booking/" + bookingId)
            .then()
                .statusCode(403);
    }

    @Test
    @Story("Full CRUD cycle")
    @DisplayName("Создание, чтение и удаление брони с авторизацией")
    void fullBookingLifecycle() {
        // 1. Получаем токен
        String token = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body("{\"username\": \"admin\", \"password\": \"password123\"}")
            .when()
                .post("/auth")
            .then()
                .statusCode(200)
                .extract().path("token");

        // 2. Создаем бронь
        BookingDates dates = new BookingDates("2024-02-01", "2024-02-05");
        Booking booking = Booking.builder()
                .firstname("Test").lastname("User")
                .totalprice(200).depositpaid(true)
                .bookingdates(dates).build();

        int bookingId = given()
                .baseUri(BASE_URL)
                .contentType("application/json")
                .body(booking)
            .when()
                .post("/booking")
            .then()
                .statusCode(200)
                .extract().path("bookingid");

        // 3. Читаем созданную бронь и проверяем данные
        given()
                .baseUri(BASE_URL)
            .when()
                .get("/booking/" + bookingId)
            .then()
                .statusCode(200)
                .body("firstname", equalTo("Test"))
                .body("lastname", equalTo("User"));

        // 4. Удаляем бронь (токен передаем в Cookie)
        given()
                .baseUri(BASE_URL)
                .cookie("token", token)
            .when()
                .delete("/booking/" + bookingId)
            .then()
                .statusCode(201);

        // 5. Проверяем, что брони больше нет
        given()
                .baseUri(BASE_URL)
            .when()
                .get("/booking/" + bookingId)
            .then()
                .statusCode(404);
    }
}