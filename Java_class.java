public class Java_class{
	public static void main(String[] args){
		//String name ="Dev Sule Onituwo";
		//int age = 30;
		//char dollars = '$';
		//int salary = 500;
		//System.out.printf("My name is %s \n and%n I m %d years old.\nI earn %c%d per month",name,age,dollars,salary);
		//System.out.println("hello world java is fun with deve.");
		
		Car car1 = new Car("Toyota",2023);
		Car car2 = new Car("Camry",2024);
		Car car3 = new Car("Honda",2025);
	
		
		//System.out.println(car1.brand);
		//System.out.println(car2.brand);
		//System.out.println(car3.brand);
		
		System.out.printf("I have a %s.\nIt is a %d model.\n",car1.brand,car1.model);
		System.out.printf("I have a %s.\n It is a %d model.\n",car2.brand,car2.model);
		System.out.printf("I have a %s.\n It is a %d model%n",car3.brand,car3.model);
		System.out.printf("%d cars have been created.",Car.count);
	}
}