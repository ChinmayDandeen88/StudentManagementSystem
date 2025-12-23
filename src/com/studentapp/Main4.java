package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main4 {

	private static List<Student> studentList;
	private static Scanner scanner;


	public static void main(String[] args) {
		System.out.println("************ Student Management System ***********");
		studentList = new ArrayList<Student>();

		scanner = new Scanner(System.in);

		while(true) {
			System.out.println("========= Welcome ==========");
			System.out.println("Select an Option....");
			System.out.println("1.Register a student");
			System.out.println("2.Find Student with Student Id");
			System.out.println("3.List all student information...");
			System.out.println("4.List student information in sorted order");
			System.out.println("5.exit");
			int option = scanner.nextInt();

			switch (option) {

			case 1: enrollStudent(scanner);
			break;

			case 2:findStudentById(scanner);
			break;

			case 3: printAllStudentData();
			break;

			case 4: sortByName();
			break;

			case 5: exit();
			break;

			default:System.out.println("Invalid option select,enter between 1 to 5");

			}
		}
	}


	private static void exit() {
		System.exit(0);

	}


	private static void printAllStudentData() {

		if(studentList.size()>0) {

			System.out.println("------------- PRINT ALL Student Data ----------------");
			for(Student student:studentList) {
				student.printStudentInfo();
			}
		}
		else {
			System.out.println("student list is empty...No records found");
		}

	}


	private static void findStudentById(Scanner scanner2) {
		Student studentFound = null ;
		
		System.out.println("Enter the student Is");
		String studentId = scanner2.next();
		try {
			studentFound  = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(()-> new RuntimeException("No Data found!!!"));
		}
		catch(RuntimeException e) {
			System.err.println("Student with Id "+ studentId + " Not found");
		}
		
		studentFound.printStudentInfo();

	}


	private static void enrollStudent(Scanner scanner2) {

		System.out.println("Enter the student Name");
		String studentName = scanner2.next();

		System.out.println("Enter the student Age");
		int studentAge = scanner2.nextInt();

		System.out.println("Enter the student Id");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName,studentAge,studentId);
		studentList.add(newStudent);

		while(true) {
			System.out.println("Enter the course to be enrolled..type done for exit");
			String courseName = scanner2.next();
			if(courseName.equalsIgnoreCase("done")) {
				break;
			}

			newStudent.enrolCourse(courseName);
		}

		newStudent.printStudentInfo();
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

