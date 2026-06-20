package ResponseValidator;
import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {
    public static void validateStatusCode(
            Response response,
            int expectedCode) {

        Assert.assertEquals(
                response.getStatusCode(),
                expectedCode);
    }

    public static void validateResponseTime(
            Response response,
            long maxTime) {

        Assert.assertTrue(
                response.getTime() < maxTime);
    }

    public static void validatePlaceIdPresent(
            Response response) {

        Assert.assertNotNull(
                response.jsonPath()
                        .getString("place_id"),
                "Place Id is null");
    }
}
