package services;

import api.PlaceAPI;
import io.restassured.response.Response;
import payloadBuilder.UpdatePlaceBuilder;
import payload_Object.PlaceOnMap;
import payload_Object.UpdatePlaceRequest;

public class PlaceService {
    private PlaceAPI pa = new PlaceAPI();

    public Response addPlace(PlaceOnMap p){
        return pa.addPlace(p);
    }

    public Response updatePlace(String place_id , String address){
        UpdatePlaceRequest builder = UpdatePlaceBuilder.build(place_id,address);
        return  pa.updatePlace(builder);

    }

}
