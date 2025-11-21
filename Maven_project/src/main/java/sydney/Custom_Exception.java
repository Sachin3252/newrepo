package sydney;

public class Custom_Exception {

	public static void main(String[] args) throws VotingException {
		// TODO Auto-generated method stub
		int a = 13;
		if (a>=18)
		{
		 System.out.println("Eligible for voting");	
		}
		else
		{
	     throw new VotingException ("Not eligible");
		}
			

	}

}
