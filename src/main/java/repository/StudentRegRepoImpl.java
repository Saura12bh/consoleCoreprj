package repository;

import databaseConfigration.Dbconfig;
import model.StudentReg;

public class StudentRegRepoImpl extends Dbconfig implements StudentRegRepo{

	@Override
	public boolean registerStudent(StudentReg sr) {
		try {
			ps=con.prepareStatement("insert into registration values('0',?,?,curdate())");
			ps.setInt(1, sr.getEid());
			ps.setInt(2, sr.getSid());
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

		}
		return false;
	}

}
