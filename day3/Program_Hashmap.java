package day3;

import java.util.HashMap;
import java.util.Map.*;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.TreeMap;

public class Program_Hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TreeMap<Integer,String>map=new TreeMap<Integer,String>();
		map.put(-3,"C");
		map.put(1,"A");
		map.put(-2, "B");
		map.put(3, "D");
		
		System.out.println(map);
		System.out.println(map.get(3));
		
		for (Entry<Integer, String> e:map.entrySet()) {
			System.out.println(e.getKey()+":"+e.getValue());
		}

	}

}
