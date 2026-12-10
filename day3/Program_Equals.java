package day3;

public class Program_Equals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str1="Hello";
		String str2="Hello";
		String str3=new String("Hello");
		String str4=new String("Hello");
		
		if(str1.equals(str3))
			System.out.println("one");
		if(str1==str2) //memory address
			System.out.println("two");
		if(str1==str3)
			System.out.println("three");
		
		//equals method simply checks the value.
		//while "==" checks memory reference or addresses.
		//so in this program one is printed bcz values of str1 and str3 are same. 
		//two is printed bcz memory address of str1 and str2 is same. 
		//three is not printed bcz str1 has diff memory and str3 is diff memory bcz object is created.
	}

}
