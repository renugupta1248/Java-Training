package day2;

public class Program_AccessModifier {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User1 obj=new User1();
		System.out.println(obj.getPrivateNum());
		obj.defaultNum=20;
		System.out.println(obj.defaultNum);
		obj.publicNum=10;
		obj.protectedNum=20;

	}

}
