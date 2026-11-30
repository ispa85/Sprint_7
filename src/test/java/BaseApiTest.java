import io.restassured.RestAssured;
import org.junit.Before;

public class BaseApiTest {
    @Before
    public void setup() {
        RestAssured.baseURI = "http://qa-scooter.praktikum-services.ru/";
    }
}
