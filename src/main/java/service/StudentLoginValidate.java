package service;

import model.Student;

public interface StudentLoginValidate {
	public boolean validateStudent(Student s);
	public int getStudentId(String email,String password);

}
