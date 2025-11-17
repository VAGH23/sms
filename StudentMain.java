import java.util.Scanner;
public class StudentMain 
{

	public static void main(String[] args) 
	{
		
		int choice=0;
		Student stds[]= new Student[10];
		
		do {
			
		System.out.println("\t	1. Add Student\r\n"
							+ "\t	2. Delete Student\r\n"
							+ "\t	3. Update Student\r\n"
							+ "\t	4. Display Particular Student\r\n"
							+ "\t	5. Display All Student\r\n"
							+ "\t	6. Total Number of Student\r\n"
							+ "\t	7. Exit\r\n"
							+ " ");
		
		System.out.println("Choose From The Above Options :");
		Scanner sc = new Scanner(System.in);
		
		choice = sc.nextInt();
		
		switch (choice) {
		case 1: 
			{
				Student s = new Student();
				System.out.println("Enter Student ID :");
				s.sid=sc.nextInt();
				System.out.println("Enter Student Name :");
				s.sname=sc.next();
				System.out.println("Enter Student Emailid :");
				s.semailid=sc.next();
				System.out.println("Enter Student Mobile No. :");
				s.smobileno=sc.nextLong();
				System.out.println("Enter Student m1,m2,m3 Marks :");
				s.sm1=sc.nextInt();
				s.sm2=sc.nextInt();
				s.sm3=sc.nextInt();
				
				int total = s.calculateTotalMarks();
				s.stotalmarkssecured= total;
				
				double per=s.CalculatePercentage(total);
				s.spercentage=per;
				
				s.assignGrade(per);
				
				stds[Student.totalnoofstudents]=s;
				
				Student.incTotalNoOfStudents();
				System.out.println("Student Details Added Sucessfully...!!");
				
				break;
			}
		case 2: 
		{
			System.out.println("Enter Student ID :");
			int id=sc.nextInt();
			int count=0;
			for (int i = 0; i < Student.totalnoofstudents; i++) {
				if(id==stds[i].sid)
				{
					count=0;
					
						for(int j=i+1;j<Student.totalnoofstudents;j++)
						{
							stds[i]=stds[j];
						}
					break;
				}
				else 
				{
					count++;
				}
			}
			if (count!=0) 
			{
				System.out.println("Given ID is Invalid");
			}
			else
			{
				Student.decTotalNoOfStudents();

			}
		break;
		}
		case 3: 
			{
					System.out.println("Enter Student ID :");
					int id=sc.nextInt();
					int count=0;
					for (int i = 0; i < Student.totalnoofstudents; i++) {
						if(id==stds[i].sid)
						{
							Student s = new Student();
							count=0;
							s.sid=id;
							System.out.println("Enter Student Name :");
							s.sname=sc.next();
							System.out.println("Enter Student Emailid :");
							s.semailid=sc.next();
							System.out.println("Enter Student Mobile No. :");
							s.smobileno=sc.nextLong();
							System.out.println("Enter Student m1,m2,m3 Marks :");
							s.sm1=sc.nextInt();
							s.sm2=sc.nextInt();
							s.sm3=sc.nextInt();
							
							int total = s.calculateTotalMarks();
							s.stotalmarkssecured= total;
							
							double per=s.CalculatePercentage(total);
							s.spercentage=per;
							
							stds[i]=s;
							System.out.println("Student Updated Successfully");
							break;
						}
						else 
						{
							count++;
						}
			}
			if (count!=0) 
			{
				System.out.println("Given ID is Invalid");
			}
		break;
		}
		case 4: 
			{
				System.out.println("Enter Student ID :");
				int id=sc.nextInt();
				int count=0;
				for (int i = 0; i < Student.totalnoofstudents; i++) {
					if(id==stds[i].sid)
					{
						count=0;
						stds[i].display();
						break;
					}
					else 
					{
						count++;
					}
				}
				if (count!=0) 
				{
					System.out.println("Given ID is Invalid");
				}
			break;
			}
		case 5: 
			{
				for (int i = 0; i < Student.totalnoofstudents; i++) {
					stds[i].display();
					
				}		
			break;
			}

		case 6: 
			{
			System.out.println("total number of students are :"+Student.totalnoofstudents);
			break;
			}
		case 7: 
			{
				System.out.println("Thanks for using STMS...Byee..!");
			break;
			}
		default:
			{
				System.out.println("Invalid Choice Entered,Please Re-Enter :");
			}
		}
	} while (choice!=7);
	}

}







//   \t is for tab space while printing