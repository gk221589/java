class car 
{
	void car(){
	System.out.println("car");
	}
}
class Benz extends car{
	void Benz(){
	System.out.println("it is a benz car");
	}
	
}
class Audi extends car{
	void Audi(){
	System.out.println("it is a audi car");
	}
}
class bmw extends car
{
	void bmw(){
	System.out.println("it is bmw car");
	}
}
class Driver
{
	void drive(car c){
		System.out.println("driving");
}
}
 class test
{
public static void main(String[] args) 
	{
		Driver d=new Driver();
		d.drive(new Benz());//upcasting
		d.drive(new Audi());//upcasting
		d.drive(new bmw());//upcasting
	
}
}