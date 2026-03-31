import io.restassured.RestAssured;


import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class BookingEnpoint {

    BookingEnpoint bookingEnpoint = new BookingEnpoint();

    private static final String BASE_URL = "https://restful-booker.herokuapp.com";

    public static void getAllBookings() {
        RestAssured.baseURI = BASE_URL;



        given()
                .header("Accept", "*/*")
                .when()
                .get("/booking/")
                .then()
                .statusCode(200)
                .log().all();


    }

    public void getBookingWith(){

        given()
                .header("Accept", "application/json")
                .when()
                .get("/booking/773")
                .then()
                .statusCode(200)
                .body("firstname", equalTo("Rosangela"))
                .body("lastname", equalTo("Nascimento"))
                .body("totalprice", equalTo(111))
                .body("depositpaid", equalTo(true))
                .body("bookingdates.checkin", equalTo("2024-10-07"))
                .body("bookingdates.checkout", equalTo("2024-10-17"))
                .body("additionalneeds", equalTo("Preciso de uma cama grande"));

    }


    }



