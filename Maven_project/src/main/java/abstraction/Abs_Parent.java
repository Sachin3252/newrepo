package abstraction;

public abstract class Abs_Parent {
	public abstract void show ();
	public abstract int hello ();
	public Abs_Parent()
	{
		System.out.println("WELCOME");
	}
	public Abs_Parent(int a,int b)
	{
	 	int c = a+b;
	 	System.out.println(c);
	}
	public void display()
	{
		System.out.println("HI SACHIN");
	}
	

}


