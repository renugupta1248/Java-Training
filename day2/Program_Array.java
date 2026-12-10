package day2;

import java.util.Scanner;

public class Program_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of Array");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int sum=0;
		for (int i=0;i<size;i++) {
			System.out.print("Enter element"+(i+1));
			arr[i]=sc.nextInt();
			sum=sum+arr[i];
			}
		System.out.println("sum:"+sum);
		}
	

	}


