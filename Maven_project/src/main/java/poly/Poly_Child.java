package poly;

public class Poly_Child extends Poly_Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Poly_Child obj = new Poly_Child();
		obj.display(32, 13);
		System.out.println(obj.show(77, 23));

	}
	public void display (int a,int b)
	{
		super.display(32, 13);
		int c = a+b;
		System.out.println(c);
	}
	public int show (int a,int b)
	{
		System.out.println(super.show(10, 20));
		int c = a+b;
		return c;
	}
	

}
