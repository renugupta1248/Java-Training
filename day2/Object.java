package day2;

public class Object {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Employee e1 =new Employee(101,28,100.0F);
		System.out.println("Employee1 ID: "+e1.empID+"; "+"Employee1 age: "+e1.age+"; "+"Employee1 Salary: "+e1.salary);
		
		Employee e2=new Employee(102,35,200.0F);
		System.out.println("Employee2 ID: "+e2.empID+"; "+"Employee2 age: "+e2.age+"; "+"Employee2 Salary: "+e2.salary);
		e2.IncreaseAge();
		System.out.println("Employee2 increased age: "+e2.age);
		e2.setEmpID(103);
		System.out.println("Employee2 New ID: "+e2.getEmpID());;

	}

}
