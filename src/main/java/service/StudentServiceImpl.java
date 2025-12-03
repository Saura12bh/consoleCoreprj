package service;
import java.util.List;
import model.Student;
import repository.*;
public class StudentServiceImpl implements StudentService{
	StudentRepo sr=new StudentRepoImpl();
	@Override
	public boolean addStudent(Student s) {
		// TODO Auto-generated method stub
		return sr.addStudent(s);
	}

	@Override
	public boolean deleteStudent(int sid) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateStudent(int sid) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Student> listAllStudent() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean searchByEmail(String email) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<Student> searchByDepartment(String department) {
		// TODO Auto-generated method stub
		return null;
	}

}
