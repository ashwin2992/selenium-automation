package FactoryPattern;



public class CarTest {
public static void main(String[] args) { 
CarFactory factory = new CarFactory();
 
Car suvCar=factory.getCar ("SUV");
suvCar.assemble();

Car sedanCar=factory.getCar("SEDAN"); 
sedanCar.assemble();
Car minicar=factory.getCar("MINI"); 
minicar.assemble();

}
}