package assignment;

public class Student extends Person
{
	int studendId;
	String course;
	
	Student(int studid, String course)
	{
		super("Kriyansh", 19);
		this.studendId=studid;
		this.course=course;
	}
	
	public void StudentDetails()
	{
		System.out.println("Person Name :"+name);
		System.out.println("Person Age "+age);
		System.out.println("Student Id :"+studendId);
		System.out.println("Course :"+course);
	}
}
