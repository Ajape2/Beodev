public class Car{
	String brand ;
	int model;
	
	static int count = 0;
	
	
	
	Car(String brand,int model){
		this.brand = brand;
		this.model = model;
		Car.count += 1;
	}
}