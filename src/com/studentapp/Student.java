package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public Student(String name, int age, String studentId) {
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>(); 
		}
		// Initialization of courses -- List is Interface & Array is its method
	}

	private boolean validateStudentId(String studentId) {

		String studentIdRegex = "S-\\d+$";
		Pattern StudentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = StudentIdPattern.matcher(studentId);

		if(studentIdMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invalid Student Id.........");
		}
		return false;
	}

	public void enrolCourse(String course) {
		if(validateCourseName(course)) {
			if(!courses.contains(course)) {
				courses.add(course);
				//System.out.println("Student course added successfully.....");		
			}
			else {
				System.err.println("Student is already enrolled to the course "+ course );
			}
		}
	}

	
	public void printStudentInfo() {
		System.out.println("======== Student Information ===========");
		System.out.println("Student name:"+ name);
		System.out.println("Student Age:"+ age);
		System.out.println("Student Id:"+ studentId);
		System.out.println("enrolled courses:"+ courses);
	}

	@Override
	public String toString() {
		return "Student [name= " + name + ", age=" + age +",studentId =" + studentId + ",courses=" + courses;
	}
	
	
	public boolean validateAge(int age) {
		if(age>=19 && age <=35) {
			return true;
		}
		else {
			System.err.println("Invalid age !!! ");
			return false;
		}
	}

	public boolean validateName(String name) {

		String nameRegex ="^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);

		if(nameMatcher.matches()) {
			return true;
		}
		else {
			System.err.println("Invalid Name !!! Please enter alphabets only");
			return false;
		}

	}

	public boolean validateCourseName(String course) {
		if(course.equalsIgnoreCase("Java")|| course.equalsIgnoreCase("Selenium") || course.equalsIgnoreCase("Devops")) {
			return true;
		}
		else {
			System.err.println("Invlaid course Name "+ course + "!!! Please select the mentioned course such { Java,Selenium,Devops }");
			return false;
		}
	}




}
