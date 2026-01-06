package utility;

import io.restassured.path.json.JsonPath;

public class ReusableMethods {
	
	public static JsonPath stringToJson(String response) {
		return new JsonPath(response);
		
	}
	

}
