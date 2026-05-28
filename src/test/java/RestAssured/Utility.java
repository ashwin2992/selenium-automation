package RestAssured;

import java.util.Random;

import org.testng.annotations.Test;

public class Utility {

	@Test
	public static String randomName() {

		String[] firstNames = {"John", "Emma", "Olivia", "Ava", "Isabella", "Sophia", "Robin"};
		  String[] lastNames = {"Doe", "Smith", "Johnson", "Williams", "Jones", "Brown", "Hood"};
		    Random random = new Random();

		        String randomName = firstNames[random.nextInt(firstNames.length)] + " " + lastNames[random.nextInt(lastNames.length)];
		        System.out.println("Random name: " + randomName);
		        return randomName;

	}

	public static String getJob() {

		String[] jobNames= {"engineer","doctor","trainer","banker"};
		Random random= new Random();
		String randomJobName= jobNames[random.nextInt(jobNames.length)];
		System.out.println("Random job name" +randomJobName);
		return randomJobName;
	}
}
