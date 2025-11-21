package sample_collection;

import java.util.ArrayList;
import java.util.Iterator;

public class Array_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList <String> al = new ArrayList <String> ();
		al.add("English");
		al.add("Maths");
		al.add("G.K");
		al.add("Computer");
		System.out.println(al);
	    ArrayList <String> bl = new ArrayList <String> ();
	    bl.add("BlueBerry");
	    bl.add("BlueBells");
	    bl.add("RedHouse");
	    bl.add("PowerHouse");
	    System.out.println(bl);
	    //addAll - add the elements from one list to another list
	    System.out.println(al.addAll(bl));
	    System.out.println(al);
	    System.out.println(bl.addAll(al));
	    System.out.println(bl);
	    //containsAll - to check 
	    System.out.println(al.containsAll(bl));
	    System.out.println(al);
	    System.out.println(bl.containsAll(al));
	    //isEmpty to check our list is empty or not
	    System.out.println(al.isEmpty());
	    System.out.println(bl.isEmpty());
	    //size to check the size of the list
	    System.out.println(al.size());
	    Iterator <String> It = al.iterator ();
	    while (It.hasNext())
	    {
	    	 System.out.println(It.next());
	    }
	    It.remove();
	    System.out.println(al);
		
		
		
		

	}

}
