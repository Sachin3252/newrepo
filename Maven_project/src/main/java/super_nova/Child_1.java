package super_nova;

public class Child_1 extends Parent1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child_1 obj = new Child_1 ();
		obj.hit();
		//obj.hash();
		//obj.bash(56, 100);
		
			

	}
      public void hit ()
      {
    	   System.out.println("29/10/25");
    	   super.hash();
    	   this.big();
      }
      public void big ()
      {
    	   System.out.println("THIS IS ANOTHER WORLD");
    	   super.bash(56, 100);
      }
}
