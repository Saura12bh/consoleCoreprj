package repository;

import databaseConfigration.Dbconfig;
import model.Student;

public class StudentLoginValidateRepoImpl extends Dbconfig implements StudentLoginValidateRepo {

	@Override
	public boolean validateStudent(Student s) {
		try {
			ps=con.prepareStatement("select * from student where email=? and password=?");
			ps.setString(1, s.getEmail());
			ps.setString(2, s.getPassword());
			rs=ps.executeQuery();
			if(rs.next())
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

		}
		return false;
	}

	@Override
	public int getStudentId(String email, String password) {
		try {
			ps=con.prepareStatement("select * from student where email=? and password=?");
			ps.setString(1, email);
			ps.setString(2, password);
			rs=ps.executeQuery();
			if(rs.next())
			{
				return rs.getInt(1);
			}
			else {
				return 0;
			}
		}
		catch(Exception e)
		{
			System.out.println(e);
			return 0;
		}
	}

}
