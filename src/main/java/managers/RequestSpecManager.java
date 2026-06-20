package managers;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;

public class RequestSpecManager {
    public static RequestSpecification getRequestSpec(){
        return new RequestSpecBuilder().
        setBaseUri(
                ConfigReader.getInstance()
                        .getBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addQueryParam("key", ConfigReader.getInstance().getApiKey())
                .build();


    }

}
