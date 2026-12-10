package day4;

public class Program_MultipleCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			System.out.println("Hello");
			int num=10/0;
			System.out.println("bye");
		}catch (ArrayIndexOutOfBoundsException ex){
			
			System.out.println("Exception array");
			
		}catch(Exception ex) {
			System.out.println("Generic Exception");
		}

	}

}
