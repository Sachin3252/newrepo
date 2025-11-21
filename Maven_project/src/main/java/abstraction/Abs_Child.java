package abstraction;

public class Abs_Child extends Abs_Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Abs_Child obj = new Abs_Child();
		obj.show();
		System.out.println(obj.hello());
		obj.display();
		obj.bash();*/
		//reference creation of abstraction
		Abs_Parent obj1 = new Abs_Child(32,70);
		obj1.display();
		System.out.println(obj1.hello());
		obj1.hello();
	
		
		
		
				

	}
	public Abs_Child (int a, int b)
	{
		super(20,30);
		int c = a+b;
		System.out.println(c);
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		int a = 32;
		int b = 50;
		int c = (a+b);
		System.out.println(c);
		
	}

	@Override
	public int hello() {
		// TODO Auto-generated method stub
		int a = 64;
		int b = 23;
		int c = (a-b);
		return c;
		
		
	}
	public void bash()
	{
		System.out.println("HI DUBAI");
	}
	

}
