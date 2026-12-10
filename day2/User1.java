package day2;


public class User1 {
		private int privateNum; //within the class only
		int defaultNum;
		protected int protectedNum; 
		public int publicNum;
		void print() {
			System.out.println(privateNum);
		}
		int getPrivateNum() {
			return privateNum;
		}
	}
	


