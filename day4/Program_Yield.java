package day4;

class MyThreadB implements Runnable{
	public void run() {
		System.out.println("Thread Started:" +Thread.currentThread().getId());
		
		if (Thread.currentThread().getPriority()!=Thread.MAX_PRIORITY)
			Thread.yield();
		
		System.out.println("Thread Completed: "+Thread.currentThread().getId());
	}
}

public record Program_Yield() {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		MyThreadB t1=new MyThreadB();
		Thread thread1=new Thread(t1);
		thread1.start();
		
		MyThreadB t2=new MyThreadB();
		Thread thread2=new Thread(t2);
		thread2.setPriority(Thread.MAX_PRIORITY);
		thread2.start();
	}

}
