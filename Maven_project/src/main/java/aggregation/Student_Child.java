package aggregation;

public class Student_Child {
	String address;
	Student_Parent ref;
	public Student_Child (String address, Student_Parent ref)
	{
		this.address = address;
		this.ref = ref;
	}
	public void show ()
	{
		System.out.println(address);
		System.out.println(ref.rollnumber + ref.name);
	}

	public static void main(String[] args) {
		Student_Parent obj = new Student_Parent ("SACHIN", 32);
		Student_Child obj1 = new Student_Child ("SA cottage",obj);
				obj1.show();
		
		
		// TODO Auto-generated method stub
		

	}

}
