package day4;

public class Program_Exception2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("Hello");
			int num=10/0;
		}catch(Exception ex){
			System.out.println(ex.getMessage());
		}
		
		System.out.println("Exception Handelled");

	}

} 