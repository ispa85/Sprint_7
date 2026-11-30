package steps;

import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierModel;
import org.apache.http.HttpStatus;

import static data.CourierData.*;
import static io.restassured.RestAssured.given;
import static org.apache.http.HttpStatus.*;

public class CourierSteps {

    @Step("Create courier")
    public static Response createCourier(CourierModel courier){
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_PATH_CREATE)
                .then()
                .extract().response();

    }

    @Step("Login courier")
    public static Response loginCourier(CourierModel courier) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_PATH_LOGIN)
                .then()
                .extract().response();
    }
    @Step("Get courier ID")
    public static int getCourierId(CourierModel courier) {
        return loginCourier(courier)
                .then()
                .statusCode(SC_OK)
                .extract()
                .jsonPath()
                .getInt("id");
    }

    @Step("Delete courier")
    public static Response deleteCourier(int courierId) {
        return given()
                .log().all()
                .when()
                .delete(COURIER_PATH_DELETE + courierId)
                .then()
                .extract().response();
    }


}
