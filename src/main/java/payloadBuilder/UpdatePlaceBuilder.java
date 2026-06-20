package payloadBuilder;

import payload_Object.UpdatePlaceRequest;
import utils.ConfigReader;

import java.util.HashMap;
import java.util.Map;

public class UpdatePlaceBuilder {

    public static UpdatePlaceRequest build(String place_id,String address){
        UpdatePlaceRequest r = new UpdatePlaceRequest();
        r.setPlace_id(place_id);
        r.setAddress(address);
        r.setKey(ConfigReader.getInstance().getApiKey());
        return r;
    }


}
