package day3;
import java.util.*;

public class Program_List {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer>list=new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		System.out.println(list);
		Integer first=list.get(0);
		System.out.println("First: "+first);
		list.remove(0);
		System.out.println(list);
		list.set(0, 200);
		System.out.println(list);
		
		List<Integer>listB=new ArrayList<Integer>();
		listB.add(40);
		listB.add(50);
		listB.add(60);
		list.addAll(listB);
		System.out.println(list);
		System.out.println("contains 70: "+list.contains(70));
		System.out.println("Size of List: "+list.size());
		
		for(Integer num:list) {
			System.out.print(num+":");
		}
		ListIterator<Integer>it=list.listIterator();
		int num1=it.next();
		System.out.println("\n"+num1);
		int num2=it.next();
		System.out.println(num2);
		it.previous();
		Integer num3=it.previous();
		System.out.println(num3);

	}

}
