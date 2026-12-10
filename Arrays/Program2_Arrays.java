package Arrays;

public class Program2_Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int [] age=new int[5]; //new keyword is used to initialize memory
		age [0]=50;
		age [1]=51;
		age [2]=52;
		age [3]=53;
		age [4]=54;
		int sum=0;
		int max=age[0];
		System.out.println("All the elements of array are: ");
		for (int index=0;index<age.length; index++) {
			System.out.print(age[index]+ " ");
			sum=sum+age[index];
			if(age[index]>max)
				max=age[index];
			
		}
		System.out.println();
		System.out.println();
		System.out.println("Avg age is : "+sum/age.length);
		System.out.println();
		System.out.println("Max age is :"+max);
		System.out.println();
		System.out.println("All the elements of array in reverse are: ");
		for (int index=age.length-1;index>=0;index--) {
			System.out.print(age[index]+ " ");
		
		}
		
	}

}
