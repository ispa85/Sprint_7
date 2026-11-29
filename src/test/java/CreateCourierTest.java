import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import model.CourierModel;
import org.junit.Test;
import org.junit.After;

import static data.CourierData.*;
import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.equalTo;
import static steps.CourierSteps.*;

public class CreateCourierTest extends BaseApiTest {

    private CourierModel courier;

    @Test
    @DisplayName("Create courier")
    @Description("Test to create courier")
    public void testCreateCourierSuccess() {
         courier = new CourierModel(getUniqueLogin(), PASSWORD, FIRSTNAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
    }

    @Test
    @DisplayName("Create courier with existing login")
    @Description("Test to create courier with wrong login")
    public void createCourierWithExistingLogin() {
        String login = getUniqueLogin();
         courier = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(courier).then().statusCode(201);

        CourierModel duplicate = new CourierModel(login, PASSWORD, FIRSTNAME);
        createCourier(duplicate)
                .then()
                .log().all()
                .statusCode(SC_CONFLICT)
                .body("message", equalTo("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Create courier without login")
    @Description("Test for creation courier with empty login")
    public void testCreateCourierNoLogin() {
        CourierModel noLoginCourier = new CourierModel("", PASSWORD, FIRSTNAME);
        createCourier(noLoginCourier)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Create courier without password")
    @Description("Test for creation courier with empty password")
    public void testCreateCourierNoPassword() {
        CourierModel noPasswordCourier = new CourierModel(getUniqueLogin(), "", FIRSTNAME);
        createCourier(noPasswordCourier)
                .then()
                .log().all()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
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


