package assignment1;

public class Contract extends Employee { 
	int workingHours;
	Contract (String name, double paymentHour, int workingHours){
		super (name,paymentHour);
		this.workingHours = workingHours;
		
		
		
	}
	/*double calculateSalary() {
		return paymentHour*workingHours;
	}*/
	@Override
	double calculateSalary() {
		// TODO Auto-generated method stub
		return paymentHour*workingHours;
	}
	
	
	
	

}
