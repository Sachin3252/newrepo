package new_access;

import access.Specifier;

public class Access_1 extends Specifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Access_1 obj = new Access_1 ();
		obj.pubmethod();
		//obj.privemethod();
		obj.protmethod();
		//obj.defmethod();
		Specifier obj1 = new Specifier ();
		obj1.pubmethod();
		
	}

}
