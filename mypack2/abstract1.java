package mypack2;
abstract class vehicle
{
	abstract void drive();
	void applybreak()
	{
		System.out.println("break applied");
	}
}
class car extends vehicle
{
	void drive()
	{
		System.out.println("drive car");
	}
	void changegear()
	{
		System.out.println("change gear");
	}
}
public class abstract1 {

	public static void main(String[] args) {
		
		vehicle s = new car();
		s.drive();
		s.applybreak();
		car t = new car();
		t.changegear();

	}

}


//System.out.println("Emp No:  Emp Name:  Department:  Designation:  Salary:");
// System.out.println(emp_ID+"\t "+emp_name+"\t"+emp_dept+"\t"+emp_designation+"\t"+emp_sal);
