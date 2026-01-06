package stepdefinitions;

import io.cucumber.java.Before;
import utility.ReusableMethods;

public class Hooks {
	
	@Before("@DeletePlace")
	public void beforeScenario() {
		
		if(StepDefinition.place_id==null) {
			System.out.println("Since place_id is null running add place API to create a new place_id");
			StepDefinition stepDef = new StepDefinition();
			stepDef.a_payload_to_add_a_new_place_with_and("TempName", "TempLanguage", "TempAddress");
			try {
				stepDef.a_user_calls_with_request("AddPlaceAPI", "POST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			StepDefinition.place_id = ReusableMethods.stringToJson(stepDef.response.asString()).getString("place_id");
		}
	}

}
