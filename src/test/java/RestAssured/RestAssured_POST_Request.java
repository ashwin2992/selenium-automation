package RestAssured;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

public class RestAssured_POST_Request {

  int id;
	@Test
	public void postRequest()
	{


			RestAssured.baseURI="https://reqres.in";
		RestAssured.basePath="/api/users";
		String name=	Utility.randomName();
		String job= Utility.getJob();
		HashMap requestdata = new HashMap();
		requestdata.put("name",name);
		requestdata.put("job", job);

		System.out.println("name " +name);
		System.out.println("job "+job);


		System.out.println("Size of the hashmap " +requestdata.size());

	id=	given()
		.contentType("application/json").header("x-api-key","reqres-free-v1")

		.body(requestdata)

		.when()

		.post().jsonPath().getInt("id");

		//.then()
		//.statusCode(201).log().all();




	}

	@Test
	public void updateUser() {

		System.out.println("Id fetched " +id);

		String name=	Utility.randomName()+1;
		String job= Utility.getJob();
		HashMap requestdata = new HashMap();
		requestdata.put("name",name);
		requestdata.put("job", job);

		System.out.println("name " +name);
		System.out.println("job "+job);

		given()
		.contentType("application/json").header("x-api-key","reqres-free-v1")

		.body(requestdata)

		.when()

		.put("https://reqres.in/api/users/"+id)
		.then()
		.statusCode(200).log().all();


	}

	@Test
	public void deleteUser()
	{

		given()
		.contentType("application/json").header("x-api-key","reqres-free-v1")

		.when()

		.put("https://reqres.in/api/users/"+id)
		.then()
		.statusCode(200).log().all();

	}

	@Test
	public void getUserAfterDelete() {

		RestAssured.baseURI="https://reqres.in";
		RestAssured.basePath="/api/users/"+id;
		given()
			//.param("page", 2)
			.header("x-api-key","reqres-free-v1")
		.when()
			.get("https://reqres.in/api/users/"+id)
		.then()
			.statusCode(404)
			//.body("Request successful.",equals(DEFAULT_AUTH))
			.header("Connection", "keep-alive")
			//.extract().response();

			.log().all();
	}

}
