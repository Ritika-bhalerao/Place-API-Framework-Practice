package api;

import base.BaseAPI;
import constants.EndPoints;
import io.restassured.response.Response;
import payload_Object.PlaceOnMap;
import payload_Object.UpdatePlaceRequest;


/*public class PlaceAPI {
    public Response addPlace(PlaceonMap place){
        return  given()
                .header("content-Type","application/json")
                .queryParam("key","qaclick123")
                .body(place)
                .when()
                .post(EndPoints.ADD_PLACE);


    }
}*/

public class PlaceAPI extends BaseAPI {

    public Response addPlace(PlaceOnMap place) {

        return post(
                EndPoints.ADD_PLACE,
                place);
    }

    public Response updatePlace(UpdatePlaceRequest request){
        return  post(EndPoints.UPDATE_PLACE ,request);
    }
}