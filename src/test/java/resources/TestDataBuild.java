package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.Location;
import pojo.UpdatePlace;
import pojo.AddPlace;
import pojo.DeletePlace;

public class TestDataBuild {
	
	public AddPlace getAddPlacePayload(String name, String address, String language) {
		AddPlace addPlace = new AddPlace();
		Location location = new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);
		addPlace.setLocation(location);
		addPlace.setAccuracy(50);
		addPlace.setName(name);
		addPlace.setPhone_number("(+91) 983 893 3937");
		addPlace.setAddress(address);

		List<String> types = new ArrayList<String>();
		types.add("shoe park");
		types.add("shop");

		addPlace.setTypes(types);
		addPlace.setWebsite("http://google.com");
		addPlace.setLanguage(language);
		
		return addPlace;
	}
	
	public UpdatePlace getUpdatePlacePayload(String place_id , String updated_address) {
		UpdatePlace updatePlace = new UpdatePlace();
		updatePlace.setPlace_id(place_id);
		updatePlace.setAddress(updated_address);
		updatePlace.setKey("qaclick123");
		return updatePlace;
	}
	
	public DeletePlace getDeletePlacePayload(String place_id) {
		DeletePlace deletePlace = new DeletePlace();
		deletePlace.setPlace_id(place_id);
	
		return deletePlace;
	}

}
