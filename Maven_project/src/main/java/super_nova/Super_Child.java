package super_nova;

public class Super_Child extends Super_Parent {
	String color = "PINK";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Super_Child obj = new Super_Child ();
		System.out.println(obj.color);
		obj.show();


	}
     public void show ()
     {
    	  System.out.println(super.color);
    	  System.out.println(color);
     }
     
}
