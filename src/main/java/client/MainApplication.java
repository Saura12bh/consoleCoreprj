package client;
import java.sql.*;
import java.util.*;
import service.*;
import helper.*;
import model.*;
public class MainApplication {
	public static int id;
	public static void main(String[] args) throws Exception{
	Scanner sc=new Scanner(System.in);
		do {
			System.out.println("*** Welcome ****");
			System.out.println("1 ->Admin Login");
			System.out.println("2 ->Student Login");
			System.out.println("3 ->exit");

			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
				System.out.println(" Welcome Admin Page ");
				System.out.println("Enter Username");
				String username=sc.nextLine();
				System.out.println("Enter Password");
				String password=sc.nextLine();
				//model cha obj ani data model save kela
				AdminLogin al=new AdminLogin();
				al.setUsename(username);
				al.setPassword(password);

				//create service object 
				AdminService as=new AdminServiceImpl();
				//service cha obj ni apn tyachi method call krto ani tyala paramter
				//model class cha object
				boolean b=as.adminLogin(al);
				if(b==true)
				{
					System.out.println("Admin Login Successfully");
					//donhi correct asel tevha method call hoyl
					AdminHelper.startOperation();
				}
				else {
					System.out.println("Enter Valid Data...");

				}
				break;
			case 2:
				System.out.println("Welcome to Student Login");
				System.out.println("Enter email");
				String email=sc.nextLine();
				System.out.println("Enter password");
				 password=sc.nextLine();
				 Student s=new Student();
				 s.setEmail(email);
				 s.setPassword(password);
				 StudentLoginValidate sls=new StudentLoginValidateImpl();
				 b=sls.validateStudent(s);
				
				 //ha student sid ghen id madhe store krtoy
				 id=sls.getStudentId(email, password);
				 if(b==true)
				 {
					 System.out.println("Student Login Successfully");
					 StudentRegHelper.startStudentRegOperation();
				 }
				 else {
					 System.out.println("Please enter validate UserName Password");

				 }
				break;
				
			case 3:
				System.out.println("Thank you...");
				System.exit(ch);
			}
			
		}while(true);
	}

}
