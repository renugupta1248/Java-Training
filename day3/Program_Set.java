package day3;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class Program_Set {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Set<Integer>set=new LinkedHashSet<Integer>();
		set.add(30);
		set.add(30);
		set.add(20);
		set.add(10);
		
		System.out.println(set);
		Iterator<Integer>it=set.iterator();
		while(it.hasNext()) {
			System.out.println(it.next()+":");
		}

	}

}
