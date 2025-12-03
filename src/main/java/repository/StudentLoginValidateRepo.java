package repository;

import model.Student;

public interface StudentLoginValidateRepo {
	public boolean validateStudent(Student s);
	public int getStudentId(String emil,String password);
}
