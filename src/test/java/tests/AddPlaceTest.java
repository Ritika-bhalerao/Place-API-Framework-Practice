package tests;

import api.PlaceAPI;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import payloadBuilder.AddPlaceBuilder;
import payloadBuilder.UpdatePlaceBuilder;
import payload_Object.PlaceOnMap;
import services.PlaceService;
import utils.ExcelReader;


import java.util.HashMap;
import java.util.Map;

public class AddPlaceTest {

    /*private final PlaceAPI api = new PlaceAPI();

    @Test
    public void addPlaceTest() {

        // Read Test Data
        Map<String, String> data =
                ExcelReader.getData(
                        "place.xlsx",
                        "Sheet1");

        // Build Payload
        PlaceOnMap payload =
                AddPlaceBuilder.buildPlace(data);

        // Call API
        Response response =
                api.addPlace(payload);

        // Validations
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Status code validation failed");

        Assert.assertEquals(
                response.jsonPath()
                        .getString("status"),
                "OK",
                "Status validation failed");

        Assert.assertNotNull(
                response.jsonPath()
                        .getString("place_id"),
                "Place ID is null");
    }
}*/

    // ------------------------------
    private final PlaceService ps = new PlaceService();
    private String placeId;
    private final PlaceService placeService =
            new PlaceService();

    @Test
    public void addPlaceTest() {
        Map<String, String> data = ExcelReader.getData("place.xlsx", "AddPlace");
        PlaceOnMap p = AddPlaceBuilder.buildPlace(data);

        Response res = ps.addPlace(p);

        Assert.assertEquals(
                res.getStatusCode(),
                200,
                "Status code validation failed");

        placeId = res.jsonPath().getString("place_id");
    }
@Test
    public void updateAddressTest() {
        Map<String, String> data = ExcelReader.getData("place.xlsx", "update_address");
        Response response =
                placeService.updatePlace(
                        placeId,
                        data.get("update_address"));
    }
}