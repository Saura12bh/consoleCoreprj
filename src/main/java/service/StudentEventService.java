package service;

import java.util.List;

import model.Event;
import model.Student;

public interface StudentEventService {
	public List<Student> getALlRegStudent(int eid);
	public List<Event>   getAllRegEvent(int sid);
	public Event getEventCapacityDetails(int eid);
}
