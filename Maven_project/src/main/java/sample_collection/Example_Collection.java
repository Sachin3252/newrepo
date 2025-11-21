package sample_collection;

import java.util.ArrayList;
import java.util.List;

public class Example_Collection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List <String> l = new ArrayList <String> ();
		System.out.println(l);
		//add - to add an elements in the collection.
		l.add("colors");
		l.add("Green");
		l.add("Pink");
		l.add("Black");
		l.add("Green");
		System.out.println(l);
		//indexOf - to return the index of the elements
		System.out.println(l.indexOf("Green"));
		//Last indexOf - to return the index of the elements if there is repetition then it show the last index
		System.out.println(l.lastIndexOf("Green"));
		System.out.println(l.indexOf("Blue"));
		//contains - to check weather an object is present or not
		System.out.println(l.contains("Black"));
		//remove - to remove an object
		System.out.println(l.remove(2));
		System.out.println(l);
		System.out.println(l.remove("Green"));
		System.out.println(l);
		//get - to get the element based index position
		System.out.println(l.get(1));
		for(int i=0; i<=2; i++)
		{
			System.out.println(l.get(i));
		}
		for (String ex:l )
		{
			System.out.println(ex);
		}
	}
}
	
	
	
		
	


