import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import org.junit.After;
import org.junit.Test;

import static data.CourierData.*;
import static org.hamcrest.CoreMatchers.notNullValue;
import static org.hamcrest.Matchers.equalTo;
import static steps.CourierSteps.*;

public class LoginCourierTest extends BaseApiTest {

    private CourierModel courier;

    @Test
    @DisplayName("Successful login")
    public void loginCourierSuccess(){

        String login = getUniqueLogin();
        courier = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(courier).then().statusCode(201);

        Response loginResponse =
                loginCourier(courier)
                .then()
                .log().all()
                .statusCode(200)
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
                .statusCode(400)
                .body("message",equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Login with empty password")
    public void loginCourierEmptyPassword(){
        String login = getUniqueLogin();
        courier = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(courier).then().statusCode(201);

        CourierModel noPasswordCourier = new CourierModel(login,"",FIRSTNAME);

        loginCourier(noPasswordCourier)
                .then()
                .log().all()
                .statusCode(400)
                .body("message",equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Login with wrong password")
    public void loginCourierWrongPassword() {
        String login = getUniqueLogin();
        courier = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(courier).then().statusCode(201);

        CourierModel wrongPassword = new CourierModel(login, "0000", FIRSTNAME);
        loginCourier(wrongPassword)
                .then()
                .log().all()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Login with wrong login")
    public void loginCourierWrongLogin() {
        String login = getUniqueLogin();
        courier = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(courier).then().statusCode(201);

        int courierId = getCourierId(courier);
        deleteCourier(courierId)
                .then()
                .log().ifValidationFails();

        CourierModel wrongPassword = new CourierModel(login, PASSWORD, FIRSTNAME);
        loginCourier(wrongPassword)
                .then()
                .log().all()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @After
    public void cleanUp() {
        if (courier != null) {
            Response loginResponse = loginCourier(courier);
            if (loginResponse.statusCode() == 200) {
                deleteCourier(loginResponse.jsonPath().getInt("id"));
            }
        }
    }


}
