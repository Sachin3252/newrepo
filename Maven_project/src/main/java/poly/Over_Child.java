package poly;

public class Over_Child extends Over_Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Over_Child obj = new Over_Child ();
		obj.vision();
        
	}

	@Override
	public void vision() {
		// TODO Auto-generated method stub
		super.vision();
		System.out.println("GOOD MORNING");
	}

}
