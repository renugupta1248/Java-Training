package day2;

public class Employee {
	
	int empID;
	int age;
	float salary;
	Employee(int empID1, int age1, float salary1){    //here this is a constructor or a method having no return type and with the  name same as calss name;
		empID=empID1;
		age=age1;
		salary=salary1;
		System.out.println("Constructor Called");
	}
	void IncreaseAge() {
		age++;
	}
	int getEmpID() 
	{
		return empID;
		
	}
	void setEmpID(int empID1) {
		empID=empID1;
	}

}
