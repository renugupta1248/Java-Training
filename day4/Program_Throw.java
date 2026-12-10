package day4;

public class Program_Throw {
	
	static void checkAge(int age)throws Exception{
		if (age<18) {
			throw new Exception("Underage Exception");
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			System.out.println("Hello");
			checkAge(15);
			System.out.println("Bye");
		}
		catch(Exception ex){
		
			System.out.println(ex.getMessage());
		}

	}

}
