//Business Logic Class
class Student
{
int sid;							//instance variable
String sname;						//instance variable
String semailid;					//instance variable
long smobileno;						//instance variable
final static int totalmarks=300;		//static variable
int sm1;							//instance variable
int sm2;							//instance variable
int sm3;							//instance variable
int stotalmarkssecured;				//instance variable
static int totalnoofstudents;			//static variable
double spercentage;					//instance variable
char sgrade;						//instance variable

	public void display()
	{
		System.out.println(" student id : "+(sid));
		System.out.println(" Student Name : "+(sname));
		System.out.println(" Student emailid : "+(semailid));
		System.out.println(" Student mobileno : "+(smobileno));
		System.out.println(" Student m1 marks : "+(sm1));
		System.out.println(" Student m2 marks : "+(sm2));
		System.out.println(" Student m3 marks : "+(sm3));
		System.out.println(" Student TotalMarks Secured : "+(stotalmarkssecured));
		System.out.println(" Student Percentage  : "+(spercentage));
		System.out.println(" Total no. of students : "+(Student.totalnoofstudents));
		System.out.println(" Student Grade : "+(sgrade));
		
	}
	
	public int calculateTotalMarks()
	{
		return sm1 + sm2 + sm3;
	}
	public static void incTotalNoOfStudents()
	{
		totalnoofstudents++;
	}
	public static void decTotalNoOfStudents()
	{
		totalnoofstudents--;
	}
	public double CalculatePercentage(int total)
	{ 
		return (double)total/(double)totalmarks*100;
	}
	
	public void assignGrade(double percentage)
	{
		
		if(percentage >=70.0)
		{
			sgrade = 'A';
		}
		else if(percentage >=60.0 && percentage <70.0)
		{
			sgrade = 'B';
		}
		else if(percentage >=50.0 && percentage <60.0)
		{
			sgrade = 'C';
		}
		else if(percentage >=40.0 && percentage <50.0)
		{
			sgrade = 'D';
		}
		else if(percentage >=30.0 && percentage <40.0)
		{
			sgrade = 'E';
		}
		else
		{
			sgrade = 'F';
		}
		
	}
			//display()
}
