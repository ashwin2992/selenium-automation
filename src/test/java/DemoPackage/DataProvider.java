package DemoPackage;

import org.testng.annotations.Test;

public class DataProvider {


	@Test(dataProvider="DPD")
	public void login(String email,String password)
	{
		System.out.println(email);
		System.out.println(password);

	}
	@org.testng.annotations.DataProvider(name="DPD")
	public Object[][] getData()
	{

	Object[][] data= {
			{"abc@gmail.com","abc"},{"xyz@yahoo.com","xyz"}	,{"prq@hotmail.com","pqr"}};
			return data;
	}


}

