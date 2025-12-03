package helper;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import client.MainApplication;
import model.Event;
import service.EventService;
import service.EventServiceImpl;
import service.*;
import model.*;
public class StudentRegHelper {

	public static void startStudentRegOperation()
	{
		Scanner sc=new Scanner(System.in);
		List<Event> list;
		EventService es = new EventServiceImpl();
		boolean home=true;
		do {
			System.out.println("1.View All Event ");
			System.out.println("2. View Upcoming Event");
			System.out.println("3. Register Event");
			System.out.println("4. Back to Home Page");

			System.out.println("Enter your choice");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:
				System.out.println("All Event are below");
				list = new ArrayList<Event>();
				list = es.listAllEvent();

				System.out.println("eid" + "\t" + "name" + "\t" + "edate" + "\t" + "venue" + "\t" + "capacity");
				list.forEach((e1) -> System.out.println(e1.getEid() + "\t" + e1.getName() + "\t" + e1.getEdate() + "\t"
						+ e1.getVenue() + "\t" + e1.getCapacity()));

				break;
			case 2:
				System.out.println("All Upcoming Event from Today");
				list = new ArrayList<>();
				list = es.listUpcoming();

				System.out.println("eid" + "\t" + "name" + "\t" + "edate" + "\t" + "venue" + "\t" + "capacity");
				list.forEach((e1) -> System.out.println(e1.getEid() + "\t" + e1.getName() + "\t" + e1.getEdate() + "\t"
						+ e1.getVenue() + "\t" + e1.getCapacity()));
				break;
				
			case 3:
				System.out.println("All Upcoming Event from Today");
				list = new ArrayList<>();
				list = es.listUpcoming();

				System.out.println("eid" + "\t" + "name" + "\t" + "edate" + "\t" + "venue" + "\t" + "capacity");
				list.forEach((e1) -> System.out.println(e1.getEid() + "\t" + e1.getName() + "\t" + e1.getEdate() + "\t"
						+ e1.getVenue() + "\t" + e1.getCapacity()));
				
			System.out.println("-------------------------------------------");

				System.out.println("Select Event Id to register for the Event");
				int eid=sc.nextInt();	
				//model obj
				StudentReg sr=new StudentReg();
				sr.setEid(eid); //eid set kela
				sr.setSid(MainApplication.id);//sid set kela
				 StudentRegService srs=new StudentRegServiceImpl();
				 boolean b=srs.registerStudent(sr);
				if(b==true)
				{
					System.out.println("Registration Succesfully");
				}
				else {
					System.out.println("Registration not Succesfully");
				}
				break;
			case 4:
				home=false;
			}
		}while(home==true);


	}
}
