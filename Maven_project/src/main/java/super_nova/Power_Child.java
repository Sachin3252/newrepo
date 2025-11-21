package super_nova;

public class Power_Child extends Power_Parent{

	public static void main(String[] args) {
		Power_Child obj = new Power_Child();
		Power_Parent obj1 = new Power_Parent(5,6);
		//Power_Child obj2 = new Power_Child (32,68);
				
	}
		// TODO Auto-generated method stub
		public Power_Child ()
		{
			//super(5,6);
			this(3,4);
		 System.out.println("Tomorrow Nov 1st");	
		}
		public Power_Child (int a,int b)
		{
			
			System.out.println(a+b);
		}
		

	

}
