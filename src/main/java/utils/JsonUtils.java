package utils;

import io.restassured.response.Response;

public class JsonUtils {
    public static String getString(
            Response response,
            String path) {

        return response
                .jsonPath()
                .getString(path);
    }
}
