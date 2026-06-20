package payloadBuilder;

import payload_Object.Location;
import payload_Object.PlaceOnMap;

import java.util.Arrays;
import java.util.Map;

public class AddPlaceBuilder {
    public static PlaceOnMap buildPlace(
            Map<String, String> data) {

        Location location = new Location();

        location.setLat(
                Double.parseDouble(data.get("lat")));

        location.setLng(
                Double.parseDouble(data.get("lng")));

        PlaceOnMap place = new PlaceOnMap();

        place.setLocation(location);
        place.setAccuracy(
                (int) Double.parseDouble(
                        data.get("accuracy")));
        place.setName(data.get("name"));
        place.setPhone_number(data.get("phone_number"));
        place.setAddress(data.get("address"));
        place.setWebsite(data.get("website"));
        place.setLanguage(data.get("language"));

        place.setTypes(Arrays.asList(
                data.get("type1"),
                data.get("type2")));

        return place;
    }
}
