package day4;

public class Program_Finally {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			System.out.println("Hello");
			//int num=10/0;
			int arr[]= {10,20,30};
			System.out.println(arr[1]);
			System.out.println("bye");
			System.exit(1);
			
		}catch(Exception ex) {
			
			System.out.println(ex.getMessage());
			
		}
		finally {
			System.out.println("It will always execute");
		}

	}

}
