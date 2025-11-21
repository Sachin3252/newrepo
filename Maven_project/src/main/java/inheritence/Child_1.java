package inheritence;

public class Child_1 extends Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child_1 obj = new Child_1 ();
		obj.sum(32, 10);
		obj.show();
		

   }
	 public void sum (int a,int b)
	 {   
		  int c = a+b;
		  System.out.println("The sum is "+c);
	 }

}
