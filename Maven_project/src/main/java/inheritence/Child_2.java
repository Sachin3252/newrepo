package inheritence;

public class Child_2 extends Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child_2 obj = new Child_2 ();
		obj.minimize(65, 32);
		obj.show();

	}

	public void minimize (int a, int b)
	{
		int c = a-b;
		System.out.println("The Result is  "+c);
	}

}
