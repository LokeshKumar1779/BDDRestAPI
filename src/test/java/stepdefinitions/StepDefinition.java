package stepdefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.junit.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import pojo.DeletePlace;
import pojo.AddPlace;
import pojo.UpdatePlace;
import resources.Utils;
import resources.TestDataBuild;
import utility.Constants;
import utility.ReusableMethods;

public class StepDefinition extends Utils{

	AddPlace addPlacePayload;
	UpdatePlace updatePlacePayload;
	DeletePlace deletePayload;
	static String place_id;
	Response response;

	TestDataBuild testDataBuild = new TestDataBuild();

	@Given("a payload to add a new place with {string}, {string}, and {string}")
	public void a_payload_to_add_a_new_place_with_and(String name, String language, String address) {
		
		addPlacePayload = testDataBuild.getAddPlacePayload(name, address, language);
		
	}

	@When("a user calls {string} with {string} request")
	public void a_user_calls_with_request(String resource, String method) throws IOException{
			
		switch (resource) {
		case "AddPlaceAPI":
			response = given().spec(getReqSpec()).body(addPlacePayload).when().post(APIResources.valueOf(resource).getResource()).then().spec(getResSpec()).extract().response();
			break;
		case "UpdatePlaceAPI":
			response = given().spec(getReqSpec()).body(updatePlacePayload).when().put(APIResources.valueOf(resource).getResource()).then().spec(getResSpec()).extract().response();
			break;
		case "DeletePlaceAPI":
			response = given().spec(getReqSpec()).body(deletePayload).when().delete(APIResources.valueOf(resource).getResource()).then().spec(getResSpec()).extract().response();
			break;
		case "GetPlaceAPI":
			response = given().spec(getReqSpec()).queryParam("place_id", place_id).when().get(APIResources.valueOf(resource).getResource()).then().spec(getResSpec()).extract().response();
			break;
		default:
			throw new RuntimeException("Supplied method is not supported..." +method);
			
		}

	}

	@Then("the API response status code should be {int}")
	public void the_api_response_status_code_should_be(int statusCode) {
		Assert.assertEquals(statusCode, response.getStatusCode());

	}

	@Then("the {string} in the response body should be {string}")
	public void the_in_the_response_body_should_be(String key, String value) {

		JsonPath add_api_response = ReusableMethods.stringToJson(response.asString());
		Assert.assertEquals(add_api_response.getString(key), value);

	}

	@Then("I retrieve the {string} from the response")
	public void i_retrieve_the_from_the_response(String placeId) {
		place_id = ReusableMethods.stringToJson(response.asString()).getString(placeId);
	}
   
	@Then("I verify that the place details retrieved using {string} match {string}")
	public void i_verify_that_the_place_details_retrieved_using_match(String resource, String expected_place_name)  throws IOException{
					
		a_user_calls_with_request(resource, "GET");
		
		String actual_place_name = ReusableMethods.stringToJson(response.asString()).getString("name");
		
		Assert.assertTrue(actual_place_name.equals(expected_place_name));

	}

	@Given("an existing {string} from the Add Place response")
	public void an_existing_from_the_add_place_response(String placeId) {
		
//			System.out.println("Place ID : " +place_id);
	}

	@Given("an update payload with address {string}")
	public void an_update_payload_with_address(String updated_address) {
		
		updatePlacePayload = testDataBuild.getUpdatePlacePayload(place_id, updated_address);
	
	}

	@Then("the API response should confirm the update was successful")
	public void the_api_response_should_confirm_the_update_was_successful() {
		
		JsonPath update_api_response = ReusableMethods.stringToJson(response.asString());
		Assert.assertEquals("Address successfully updated", update_api_response.getString("msg"));

	}

	@Then("I verify the {string} is updated to {string} when calling {string}")
	public void i_verify_the_is_updated_to_when_calling(String address, String udpate_address_exp, String resource)  throws IOException{
		
		a_user_calls_with_request(resource, "GET");
		
		String updated_address_name_actual = ReusableMethods.stringToJson(response.asString()).getString("address");
		
		Assert.assertTrue(udpate_address_exp.equals(updated_address_name_actual));

	}

	@Given("a delete payload containing a valid {string}")
	public void a_delete_payload_containing_a_valid(String placeId) {
		deletePayload = testDataBuild.getDeletePlacePayload(place_id);

	}

	@Then("the place should no longer be retrievable via {string}")
	public void the_place_should_no_longer_be_retrievable_via(String resource)  throws IOException{
	
		a_user_calls_with_request(resource, "GET");
		response.then().assertThat().statusCode(404);
	}

}
