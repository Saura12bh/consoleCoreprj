package service;

import java.util.List;

import model.Event;
import model.Student;
import repository.*;

public class StudentEventServiceImpl implements StudentEventService  {
StudentEventRepo ser=new StudentEventRepoImpl();
	@Override
	public List<Student> getALlRegStudent(int eid) {
		// TODO Auto-generated method stub
		return ser.getALlRegStudent(eid);
	}

	@Override
	public List<Event> getAllRegEvent(int sid) {
		// TODO Auto-generated method stub
		return ser.getAllRegEvent(sid);
	}

	@Override
	public Event getEventCapacityDetails(int eid) {
		// TODO Auto-generated method stub
		return ser.getEventCapacityDetails(eid);
	}

}
