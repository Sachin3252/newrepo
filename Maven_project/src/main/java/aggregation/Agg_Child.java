package aggregation;

public class Agg_Child {
	String subject;
	int mark;
	Agg_Parent ref;
	
	public Agg_Child (String subject, int mark,Agg_Parent ref)
	{
		this.subject = subject;
		this.mark = mark;
		this.ref = ref;
	}
	
	public void show ()
	{
		System.out.println(subject + mark);
		System.out.println(ref.age + ref.name);
	}

	public static void main(String[] args) {
		Agg_Parent obj1 = new Agg_Parent ("  Sachin",29);
		// TODO Auto-generated method stub
		Agg_Child obj = new Agg_Child("History  ", 98,obj1);
		obj.show();
		
				

	}

}
