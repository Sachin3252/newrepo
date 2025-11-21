package assignment;

import java.util.Scanner;

public class Salary {
double basicpay ;
double deduction ;
double bonus ;


public void vision ()
{
 Scanner s = new Scanner(System.in);	
 System.out.println("enter the basicpay");
 basicpay = s.nextDouble();
 System.out.println("enter the deduction");
 deduction = s.nextDouble();
 System.out.println("enter the bonus");
 bonus = s.nextDouble();
 
 
}
}

	