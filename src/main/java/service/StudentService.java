package service;
import model.*;
import java.util.*;
public interface StudentService {
//method sang all
	public boolean addStudent(Student s);
	public boolean deleteStudent(int sid);
	public boolean updateStudent(int sid);
	public List<Student> listAllStudent();
	public boolean searchByEmail(String email);
	public List<Student> searchByDepartment(String department);
}
