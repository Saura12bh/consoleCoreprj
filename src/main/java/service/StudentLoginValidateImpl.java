package service;

import model.Student;
import repository.*;

public class StudentLoginValidateImpl implements StudentLoginValidate {

	StudentLoginValidateRepo slr=new StudentLoginValidateRepoImpl();
	@Override
	public boolean validateStudent(Student s) {
		// TODO Auto-generated method stub
		return slr.validateStudent(s);
	}
	@Override
	public int getStudentId(String email, String password) {
		// TODO Auto-generated method stub
		return slr.getStudentId(email, password);
	}

}
