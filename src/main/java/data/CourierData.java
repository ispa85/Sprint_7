package data;

import com.github.javafaker.Faker;

public class CourierData {
    static Faker user = new Faker();
    public static String getUniqueLogin() {
        return user.name().lastName() + System.currentTimeMillis();
    }
    public static final String PASSWORD = user.regexify("[0-9]{4}");
    public static final String FIRSTNAME = "Irina";
    public static final String COURIER_PATH_CREATE = "/api/v1/courier";
    public static final String COURIER_PATH_LOGIN = "/api/v1/courier/login";
    public static final String COURIER_PATH_DELETE = "/api/v1/courier/";


}
