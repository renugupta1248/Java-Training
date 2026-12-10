package day4;

class MyThreadA extends Thread{
	public void run() {
		System.out.print(Thread.currentThread().getId()+" ");
		System.out.print(Thread.currentThread().getName()+" ");
		System.out.print(Thread.currentThread().getPriority()+" ");
		System.out.print(Thread.currentThread().getClass()+" ");
		System.out.println(Thread.currentThread().getState()+" ");
	}
}

public class Program_Thread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.print(Thread.currentThread().getId()+" ");
		System.out.print(Thread.currentThread().getName()+" ");
		System.out.print(Thread.currentThread().getPriority()+" ");
		System.out.print(Thread.currentThread().getClass()+" ");
		System.out.println(Thread.currentThread().getState()+" ");
		for(int i=1;i<=2;i++) {
			MyThreadA t1=new MyThreadA();
			t1.start();
		
		}

	}
	

}
