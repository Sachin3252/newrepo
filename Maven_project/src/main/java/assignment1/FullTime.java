package assignment1;

public class FullTime extends Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Contract obj = new Contract("Sachin",90,9);
		FullTime obj1 = new FullTime("Arun",80);
				System.out.println(obj.calculateSalary());
				System.out.println(obj1.calculateSalary());
			
		
				

	}
	FullTime (String name, double paymentHour)
	{
		super (name,paymentHour);
	}
	@Override
	double calculateSalary() {
		// TODO Auto-generated method stub
		return paymentHour*8;
	}

}
