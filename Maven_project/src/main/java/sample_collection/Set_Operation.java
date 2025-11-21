package sample_collection;

import java.util.HashSet;
import java.util.Set;

public class Set_Operation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set <String> s = new HashSet <String> ();
		s.add("Car");
		s.add("Scooty");
		s.add("Bike");
		s.add("Truck");
		s.add("Car");
		Set <String> a = new HashSet <String> ();
		a.add("100km");
		a.add("80km");
		a.add("85km");
		a.add("60km");
		System.out.println(s);
		System.out.println(a);
		s.addAll(a);
		System.out.println(s);
		s.contains("60km");
		System.out.println(s);
		s.containsAll(a);
		System.out.println(s);
		s.isEmpty();
		System.out.println(s.isEmpty());
		s.size();
		System.out.println(s.size());
		s.clear();
		System.out.println(s);
		a.remove("60km");
		System.out.println(a);
		
		
		
		
		
		
		

	}

}
