package day4;

import java.util.Arrays;
import java.util.List;

class TestUser<T>{
	T value;
	T getValue()
	{
		return this.value;
	}
	void setValue(T value) {
		this.value=value;
	}
}
class Data<T>{
	T getFirstData(List<?>list) {
		return (T)list.get(0);
	}
}

public class Program_Generics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TestUser<String>user=new TestUser<String>();
		user.setValue("Rahul");
		System.out.println(user.getValue());
		
		Data<Integer>data=new Data<Integer>();
		System.out.println(data.getFirstData(Arrays.asList(10,20,30)));

	}
	

}
