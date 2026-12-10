package day1;
import day2.User1;

public class Program5_DownCasting extends User1{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		float marks=10.5F;
		int num=(int)marks;
		System.out.println(num);
		
		long phone=98765432101234L;
		int num2=(int)phone;
		System.out.println(num2);
		
		Program5_DownCasting User1=new Program5_DownCasting();
		User1.protectedNum=20;
		
	}

}
