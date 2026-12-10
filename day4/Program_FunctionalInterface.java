package day4;
@FunctionalInterface

interface ITest
{
void hello(String Name);
}

public class Program_FunctionalInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Lamda Expression
		ITest obj=(str)->
		{
			System.out.println("Hello"+str);
		};
		obj.hello("Rajat");

	}

}
