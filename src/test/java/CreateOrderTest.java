import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.List;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.Matchers.notNullValue;
import static steps.OrderSteps.createOrder;

@RunWith(Parameterized.class)
public class CreateOrderTest extends BaseApiTest {
    private final List<String> color;

    public CreateOrderTest(List<String> color) {
        this.color = color;
    }


    @Parameterized.Parameters(name = "Цвет самоката: {0}")
    public static Iterable<Object[]> colors() {
        return Arrays.asList(new Object[][]{
                {Arrays.asList("BLACK")},
                {Arrays.asList("GREY")},
                {Arrays.asList("BLACK", "GREY")},
                {Arrays.asList()}
        });
    }
    @Test
    @DisplayName("Successful order creation")
    public void createOrderSuccess() {
        OrderModel order = new OrderModel(
                "Иван",
                "Иванов",
                "проспект Ленина 5",
                "Бутырская",
                "895066655533",
                5,
                "2026-12-15",
                "хочу самокат",
                color);
        createOrder(order)
                .then()
                .log().all()
                .statusCode(SC_CREATED)
                .body("track", notNullValue());
    }


}