package vin;

import java.util.ArrayList;
import java.util.List;

public class School {
	
	private List<Student> students;
	
	private List<Teacher> teachers;

	public School(List<Student> students) {
		super();
		this.students = students;
	}
	
	public School() {
		teachers = new ArrayList<Teacher>();
	}

}
