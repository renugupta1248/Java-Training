package day4;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class UserA implements Serializable{
	String userName;
	transient String password;
	public UserA(String userName, String password) {
		this.userName=userName;
		this.password=password;
	}
}

public class Program_Serialization {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		//object----------->>Byte Stream
		FileOutputStream fos=new FileOutputStream("C:\\Users\\mangu\\Desktop\\TestFile.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		UserA emp=new UserA("Rajat","Pass@123");
		oos.writeObject(emp);
		oos.close();
	}

}
