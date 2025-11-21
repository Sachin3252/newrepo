package sydney;

public class Eg_Throws {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		int a = 16;
		if( a>=18)
		{
		 System.out.println("Eligible for voting");	
		}
		else
		{
		 throw new Exception  ("Not eligible for voting");
		}
				
		
		

	}

}
