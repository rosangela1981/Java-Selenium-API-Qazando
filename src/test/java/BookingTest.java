import io.restassured.RestAssured;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;
org.hamcrest.Matchers.is.
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import static com.sun.org.apache.xerces.internal.util.PropertyState.is;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;


public class BookingTest {

    public String lerjson(String caminhoArquivo) throws IOException{
        return new String(Files.readAllBytes(Paths.get(caminhoArquivo)));
    }




    @Test
    public void consultaPageObjects() {
        BookingEnpoint.getAllBookings();

    }


    // Define um método de teste
    @Test
    public void testGetBooking() {
        // Configura a URL base para as requisições da API
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        // Configura e executa a requisição GET para o endpoint "/booking/"
        given() // Define as configurações da requisição (headers, parâmetros, etc.)
                .header("Accept", "*/*") //adiciona o header accept
                .when() // Indica o início da execução da requisição
                .get("/booking/") // Especifica o endpoint a ser chamado
                .then() // Define as validações da resposta
                .statusCode(200) // Verifica se o status code da resposta é 200 (OK)
                .log().all();    // Loga no console todos os detalhes da resposta (body, headers, etc.)
    }

    @Test

    public void testWithId() {

        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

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

    @Test
    public void cadastrarReserva() throws IOException{
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        String jsonBody = lerjson("src/test/java/resources/payloads/reserva.json");

        given()
                .header("Content-Type", "application/json")
                .body(jsonBody)
                .post("/booking")
                .then()
                .statusCode(200)
                .body("booking.firstname", equalTo("Rosangela"))
                .body("booking.lastname", equalTo("Nascimento"))
                .body("booking.totalprice", equalTo(111))
                .body("booking.depositpaid", (ResponseAwareMatcher<Response>) is(true))
                .body("booking.bookingdates.checkin", equalTo("2024-10-07"))
                .body("booking.bookingdates.checkout", equalTo("2024-10-17"))
                .body("booking.additionalneeds",equalTo("Breakfast"));
    }



    }

