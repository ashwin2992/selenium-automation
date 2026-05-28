package FactoryPattern;

public class CarFactory {

	public Car getCar(String carType) {
		if(carType== null) {
			return null;
		}
		
		if(carType.equalsIgnoreCase("SUV")) {
			return new Suv();
	
		}
		
		if(carType.equalsIgnoreCase("SEDAN")) {
			return new Sedan();
	
		}
		
		if(carType.equalsIgnoreCase("MINI")) {
			return new Mini();
	
		}
		return null;
	}
	
}
