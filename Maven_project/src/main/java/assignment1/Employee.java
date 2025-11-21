package assignment1;

public abstract class Employee {
	String name ; 
	double paymentHour;
	public Employee( String name, double paymentHour)
	{
		this.name = name;
		this.paymentHour = paymentHour;
	}
	abstract double  calculateSalary();
	

}
