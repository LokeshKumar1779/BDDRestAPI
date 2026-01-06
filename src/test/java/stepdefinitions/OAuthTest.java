package stepdefinitions;
import static io.restassured.RestAssured.given;

import io.restassured.path.json.JsonPath;

public class OAuthTest {
	
	public static void main(String[] args) {
		OAuthTest test = new OAuthTest();
		test.testOAuthAuthentication();
	}
	
	
	
	
	public void testOAuthAuthentication() {
		/*
		 * String authCodeString =
		 * "https://rahulshettyacademy.com/getCourse.php?code=4%2F0ATX87lN0o940e8Kmnt4zmi2szcocS3jaHvi2wg8PgSNVa8lcvYr_zpnGrImUjZFixXePQA&scope=email+openid+https%3A%2F%2Fwww.googleapis.com%2Fauth%2Fuserinfo.email&authuser=0&prompt=none";
		 * String[] parts = authCodeString.split("code="); String[] codeParts =
		 * parts[1].split("&scope="); String code = codeParts[0];
		 * System.out.println("Authorization Code: " + code);
		 * 
		 * String accessTokenResponse = given() .urlEncodingEnabled(false)
		 * .queryParams("code", code) .queryParams("client_id",
		 * "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		 * .queryParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		 * .queryParams("redirect_uri", "https://rahulshettyacademy.com/getCourse.php")
		 * .queryParams("grant_type", "authorization_code").log().all() .when()
		 * .post("https://www.googleapis.com/oauth2/v4/token") .then().log().all()
		 * .extract().response().asString();
		 * 
		 * System.out.println("Access Token Response: " + new
		 * JsonPath(accessTokenResponse).getString("access_token"));
		 */
		
		// Further processing of accessTokenResponse to extract access token and make authenticated requests can be done here.
		String courses = given()
			.queryParam("access_token", "ya29.A0Aa7pCA93eZo6qbq-P6hHy__9-UKjhApXGFnQ-B614UcPP60ewOYCfn-pI08mWAJEVQW9RXgHxlDm1e6Zi1ikv0Y5lTYlFitBJOL3o5O3CZkn21WZiONd_y2gNEuTxD58u38jY39jWUnmDS6szMivXgbeFlFfZ8c1BBkYo0lhL-SjW_aBEaoN5DOiwgp1GCtleSnQvlEiO6WxuDGxbibHx4D4kaqELc9nOdAh1k-6g8kPHVAAn8y1AjyKi8SppRxPILS7AaUHVCnDKP_1VaiT5h6BGvIaCgYKAeISARMSFQHGX2Mi8PdUlqn1unLsUCkVh8OiHg0290").log().all()
		.when()
		.get("https://rahulshettyacademy.com/getCourse.php").then().log().all().extract().response().asString();
		System.out.println(courses);
		
	}

}
