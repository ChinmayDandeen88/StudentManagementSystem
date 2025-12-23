package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Main3 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("************ Student Management System ***********");
		studentList = new ArrayList<Student>();

		Student s1 = new Student("Chinmay", 22, "S-9");
		
		s1.enrolCourse("Java");
		//s1.enrolCourse("Selenium");
		s1.printStudentInfo();

		Student s2 = new Student("Dandeen",23,"S-9");
		s2.enrolCourse("selenium");
		s2.printStudentInfo();

		Student s3 = new Student("Ramesh",25,"S-11");
		s3.enrolCourse("Devops");
		s3.printStudentInfo();
		
		Student s4 = new Student("Aray",25,"S-14");
		s4.enrolCourse("Devops");
		s4.printStudentInfo();
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		
		Student result =  findStudentById("S-10");
		sortByName();	
	}

	
	private static void sortByName() {
		
		Comparator<Student> studentNameComparator = new Comparator<Student>() {
			
			@Override
			public int compare(Student o1,Student o2) {
				return o1.getName().compareTo(o2.getName());
			}
		};
		
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList.toString());
		
	}

	public static Student findStudentById(String studentId) {
		
		Student result = null ;
		try {
		 result  = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
				 			.orElseThrow(()-> new RuntimeException("No Data found!!!"));
		}
		catch(RuntimeException e) {
			System.err.println("Student with Id "+ studentId + " Not found");
		}
		System.out.println("Result : " + result);
		return result;
	}

}

