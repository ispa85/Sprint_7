import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.getListOrders;

public class OrderListTest extends BaseApiTest {

        @Test
        @DisplayName("Get list of orders")
        public void getListOrdersSuccess () {
            getListOrders()
                    .then()
                    .log().all()
                    .statusCode(SC_OK)
                    .body("orders", notNullValue());
        }

}
