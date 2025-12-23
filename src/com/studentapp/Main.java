package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("************ Student Management System ***********");

		Student s1 = new Student("Chinmay", 22, "S-9");
		//s1.enrolCourse("Python");
		//s1.enrolCourse("C##");
		s1.enrolCourse("Java");
		s1.enrolCourse("Java");
		//s1.enrolCourse("Selenium");
		s1.printStudentInfo();
		
		Student s2 = new Student("Dandeen",23,"S-9");
		s2.enrolCourse("Java");
		s2.printStudentInfo();
		
		Student s3 = new Student("Ramesh",25,"S-11");
		s3.enrolCourse("Devops");
		s3.printStudentInfo();		
	}

}
