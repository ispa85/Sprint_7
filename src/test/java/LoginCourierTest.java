import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.CourierData.*;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;
import static steps.CourierSteps.*;

public class LoginCourierTest extends BaseApiTest {

    private CourierModel courier;

    @Before
    public void setUp() {
        String login = getUniqueLogin();
        courier = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(courier).then().statusCode(SC_CREATED);
    }

    @Test
    @DisplayName("Successful login")
    public void loginCourierSuccess(){

        Response loginResponse =
                loginCourier(courier)
                .then()
                .log().all()
                .statusCode(SC_OK)
                .body("id", notNullValue())
                .extract().response();

        int courierId = loginResponse.jsonPath().getInt("id");
        org.junit.Assert.assertTrue("id должен быть больше 0", courierId > 0);
        System.out.println("Курьер залогинен, id = " + courierId);
    }

    @Test
    @DisplayName("Login with empty login")
    public void loginCourierEmptyLogin(){
        CourierModel emptyLoginCourier = new CourierModel("",PASSWORD,FIRSTNAME) ;
        loginCourier(emptyLoginCourier)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message",equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Login with empty password")
    public void loginCourierEmptyPassword(){
        CourierModel noPasswordCourier = new CourierModel(getUniqueLogin(),"",FIRSTNAME);

        loginCourier(noPasswordCourier)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message",equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Login with wrong password")
    public void loginCourierWrongPassword() {

        CourierModel wrongPassword = new CourierModel(getUniqueLogin(), "0000", FIRSTNAME);
        loginCourier(wrongPassword)
                .then()
                .log().all()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Login with wrong login")
    public void loginCourierWrongLogin() {

        int courierId = getCourierId(courier);
        deleteCourier(courierId)
                .then()
                .log().ifValidationFails();

        CourierModel wrongPassword = new CourierModel(getUniqueLogin(), PASSWORD, FIRSTNAME);
        loginCourier(wrongPassword)
                .then()
                .log().all()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @After
    public void cleanUp() {
        if (courier != null) {
            Response loginResponse = loginCourier(courier);
            if (loginResponse.statusCode() == SC_OK) {
                deleteCourier(loginResponse.jsonPath().getInt("id"));
            }
        }
    }


}
