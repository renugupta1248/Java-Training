package Arrays;

public class Program6_MissingNumber {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			int [] arr= {1,2,3,5,6,7,8,9,10};
			
			for (int i=0;i<arr.length;) {
				if (arr[i]!=i+1) {
					int temp=i+1;
					System.out.print("Missing Number: "+temp);
					break;
				}
				else
					i++;
			}

		}

	}