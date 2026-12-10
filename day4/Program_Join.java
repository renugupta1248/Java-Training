package day4;

class Test{
	volatile int id;
}

class MyThreadE extends Thread{
	public void run() {
		System.out.println("Hello");
	}
}

public class Program_Join {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		MyThreadE t1=new MyThreadE();
		t1.start();
		t1.join();
		System.out.println("Bye");
		
		

	}
	

}
