package day4;

public class Program_Finalize {
	
	//@Override
	protected void finalize() {
		System.out.println("FINALIZE IS CALLED");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Program_Finalize obj2=new Program_Finalize();
		String obj=new String();
		obj2=null;
		System.gc();

	}

}
