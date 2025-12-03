package repository;

import java.util.List;
import databaseConfigration.Dbconfig;
import model.Student;

public class StudentRepoImpl extends Dbconfig implements StudentRepo {
	
	@Override
	public boolean addStudent(Student s) {
		try {
			ps=con.prepareStatement("insert into student values('0',?,?,?,?)");
			ps.setString(1, s.getName());
			ps.setString(2, s.getEmail());
			ps.setString(3, s.getPassword());
			ps.setString(4, s.getDepartment());
			int v=ps.executeUpdate();
			if(v>0)
			{
				return true;
			}
			else {
				return false;
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
			return false;
		}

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
