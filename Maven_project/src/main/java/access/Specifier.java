package access;

public class Specifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Specifier obj = new Specifier ();
		obj.pubmethod();
		obj.privemethod();
		obj.protmethod();
		obj.defmethod();
	}
	public void pubmethod()
	{
		System.out.println("This is public");
	}
	private void privemethod()
	{
		System.out.println("This is private");
	}
	protected void protmethod()
	{
		System.out.println("This is protected");
	}
	void defmethod()
	{
		System.out.println("This is default");
	}
	

}
