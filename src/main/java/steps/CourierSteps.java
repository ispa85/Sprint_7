package steps;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.CourierModel;

import static data.CourierData.*;
import static io.restassured.RestAssured.given;

public class CourierSteps {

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
    public static int getCourierId(CourierModel courier) {
        return loginCourier(courier)
                .then()
                .statusCode(200)
                .extract()
                .jsonPath()
                .getInt("id");
    }

    public static Response deleteCourier(int courierId) {
        return given()
                .log().all()
                .when()
                .delete(COURIER_PATH_DELETE + courierId)
                .then()
                .extract().response();
    }


}
