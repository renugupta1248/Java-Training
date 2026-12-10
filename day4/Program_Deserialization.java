package day4;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Program_Deserialization {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		FileInputStream fis=new FileInputStream ("C:\\Users\\mangu\\Desktop\\TestFile.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		//Object------>UserA explicit typecasting
		UserA emp=(UserA)ois.readObject();
		System.out.println(emp.userName+":"+emp.password);
		

	}

}
