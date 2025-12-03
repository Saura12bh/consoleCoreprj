package helper;

import java.util.Scanner;
import model.*;
import service.*;
public class StudentHelper {
	public static void startStudentOperation()
	{
		Scanner sc=new Scanner(System.in);
		StudentService ss=new StudentServiceImpl();
		boolean home=true;
		Student s=new Student();
		do {
			System.out.println("1.Add new Student ");
			System.out.println("2. View All Student");
			System.out.println("3. Update Student by sudent Nname");
			System.out.println("4. Delete Studnet Using Student ID");
			System.out.println("5. Search by Studnet email");
			System.out.println("6. Search student by department");
			System.out.println("7. Back to Admin menu ");
			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
				System.out.println("Enter Student  Information");
				System.out.println("Enter name");
				String name=sc.nextLine();
				System.out.println("Enter Email");
				String email=sc.nextLine();
				System.out.println("Enter password");
				String password=sc.nextLine();
				System.out.println("Enter Department");
				String department=sc.nextLine();
				s.setName(name);
				s.setEmail(email);
				s.setPassword(password);
				s.setDepartment(department);
				boolean b=ss.addStudent(s);
				if(b==true)
				{
					System.out.println("Student add Successfully");
				}
				else {
					System.out.println("Student not added");

				}

				break;
			case 2:
				System.out.println("Below are all Student");
				break;
			case 7:
				home=false;
			}
			
		}while(home==true);


	}
}
