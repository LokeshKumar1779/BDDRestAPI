package resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class Utils {

	static RequestSpecification reqSpecification;
	static RequestSpecBuilder reqSpecBuilder;
	static PrintStream ps;
	static Properties prop;
	
	public RequestSpecification getReqSpec() throws IOException {

		reqSpecBuilder = new RequestSpecBuilder();

		if (ps == null) {
			ps = new PrintStream(new FileOutputStream("log.txt"));
			reqSpecification = reqSpecBuilder.setBaseUri(getGlobalValues("baseUrl"))
					.addQueryParam("key", "qaclick123").addFilter(RequestLoggingFilter.logRequestTo(ps))
					.addFilter(ResponseLoggingFilter.logResponseTo(ps)).setContentType(ContentType.JSON).build();
		}
		// Add a visual separator for each new request call
        ps.println("\n**************************************************************");
        ps.println("NEW SCENARIO REQUEST - TIMESTAMP: " + new java.util.Date());
        ps.println("**************************************************************");

		

		return reqSpecification;
	}

	public ResponseSpecification getResSpec() {
		return new ResponseSpecBuilder().build();
	}
	
	public static String getGlobalValues(String key) throws IOException {
		System.out.println("key" +key);
		
		// Load properties only once and cache them. Use a relative path so it works from project root.
		if (prop == null) {
			prop = new Properties();
			String propPath = "src/test/java/resources/global.properties";
			try (FileInputStream fis = new FileInputStream(new File(propPath))) {
				prop.load(fis);
			}
		}
		return prop.getProperty(key);
		
	}

}