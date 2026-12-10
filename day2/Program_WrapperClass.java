package day2;

public class Program_WrapperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//int num=10;
		//Integer data=10;
		
		int num=10;
		Integer data=num;
		
		//int ------------->> Integer  : Autoboxing  primitive------->>Wrapper Class
		
		int num2=data;
		//Integer ------->>int  : Unboxing Wrapper class------>>Primitive
		
		char alpha='9';
		if (Character.isDigit(alpha))
			System.err.println("Digit");
		else
			System.out.println("Not Digit");
		
		String str="123";
		int num1=Integer.parseInt(str);
		System.out.println("num1:"+num1);
		num1++;
		System.out.println("num1:"+num1);

	}

}
