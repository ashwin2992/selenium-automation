package RestAssured;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
public class RestAssured_Get_Request {




	@Test(priority=1)
	public void getRequest() {

		RestAssured.baseURI="https://reqres.in";
		RestAssured.basePath="/api/users?page=2";
		given()
			.param("page", 2)
			.header("Connection", "keep-alive")
		.when()
			.get()
		.then()
			.statusCode(200)
			//.body("Request successful.",equals(DEFAULT_AUTH))
			.header("Connection", "keep-alive")
			//.extract().response();

			.log().all();



	}


	@Test(priority=2)
	public void getSingleRequest() {

		RestAssured.baseURI="https://reqres.in";
		RestAssured.basePath="/api/users/2";
		given()

			.header("Connection", "keep-alive")
		.when()
			.get()
		.then()
			.statusCode(200)
			//.body("Request successful.",equals(DEFAULT_AUTH))
			.header("Connection", "keep-alive")
			//.extract().response();

			.log().all();



	}
}
