package service;

import model.StudentReg;
import repository.*;

public class StudentRegServiceImpl implements StudentRegService {
StudentRegRepo srr=new StudentRegRepoImpl();
	@Override
	public boolean registerStudent(StudentReg sr) {
		// TODO Auto-generated method stub
		return srr.registerStudent(sr);
	}

}
