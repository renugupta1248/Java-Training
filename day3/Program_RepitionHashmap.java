package day3;

import java.util.HashMap;
import java.util.Map.Entry;

public class Program_RepitionHashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="the day today is very very very cold day";
		HashMap<String,Integer>map=new HashMap<String,Integer>();
		String[]words=str.split(" ");
		
		for (String word:words) {
			if (map.containsKey(word)) {
				int count=map.get(word);
				count++;
				map.put(word, count);
			}
			else
			{
				map.put(word,1);
			}
			
		}
System.out.println(map);
	}

}
