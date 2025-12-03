package helper;
import model.*;
import service.*;

import java.util.*;
public class StudentEventManager {
	public static void startStudentEventOperation()
	{
		List<Student>list1;
		List<Event> list2;
		Event model =new Event();
		StudentEventService ses=new StudentEventServiceImpl();
		Scanner sc=new Scanner(System.in);
		boolean home=true;
		do {
			System.out.println("1->View Registrations Event-wise:");
			System.out.println("2-> View Registrations Student-wise:");
			System.out.println("3->Check Event Capacity:");
			System.out.println("4 ->Back to Admin Page");
			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			sc.nextLine();
			switch(ch)
			{
			case 1:
				System.out.println("Enter event id to view all Registered Student");
				int eid=sc.nextInt();
				list1=new ArrayList<>();
				list1=ses.getALlRegStudent(eid);
				if(list1!=null)
				{
					System.out.println("All Student Who Register for the " + eid + "Event");
					System.out.println("sid" + "\t" + "name" + "\t" + "email" + "\t" + "department");
					list1.forEach(lst -> System.out.println(
							lst.getSid() + "\t" + lst.getName() + "\t" + lst.getEmail() + "\t" + lst.getDepartment()));
					System.out.println("______________________________________");
					
				}
				else {
					System.out.println("Not any student registed");

				}
				break;
			case 2:
				System.out.println("Enter Student id to view all Registered Event");
				int sid=sc.nextInt();
				list2=new ArrayList<>();
				list2=ses.getAllRegEvent(sid);
				if(list2!=null)
				{
					System.out.println("Events Are Below");
					System.out.println("eid" + "\t\t" + "name" + "\t\t" + "edate" + "\t\t" + "venue" + "\t\t" + "capacity");
					list2.forEach((lst) -> System.out.println(lst.getEid() + "\t" + lst.getName() + "\t\t" + lst.getEdate()
							+ "\t\t" + lst.getVenue() + "\t\t" + lst.getCapacity()));
					System.out.println("______________________________________");
					
				}
				else {
					System.out.println("not any event registed");
				}
				break;
			case 3:
				System.out.println("Enter Event Id to Display Capacity");
				eid=sc.nextInt();
				model=ses.getEventCapacityDetails(eid);
				if(model!=null)
				{
					System.out.println("\n------ Event Capacity Status ------");
				    System.out.println("Event ID        : " + model.getEid());
				    System.out.println("Event Name      : " + model.getName());
				    System.out.println("Capacity        : " + model.getCapacity());
				    System.out.println("Registered      : " + model.getRegistered());
				    System.out.println("Available Seats : " + model.getAvailable());
				    System.out.println("-----------------------------------");
				}
				else {
					System.out.println("Event Not Found");
				}
				break;
			case 4:
				home=false;
			default:
				System.out.println("Enter valide choice");

			}
		}while(home==true);
	}

}
