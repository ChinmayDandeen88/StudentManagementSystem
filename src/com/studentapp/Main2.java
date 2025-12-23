package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Stream;

public class Main2 {

	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("************ Student Management System ***********");
		studentList = new ArrayList<Student>();

		
		Scanner scanner = new Scanner(System.in);
		System.out.println("enter the student name.....");
		String name = scanner.next(); // if you want to read the input in string format, use next keyword
		System.out.println("you have entred the name "+ name);
		
		System.out.println("enter Student age...");
		int age = scanner.nextInt();// if you wan to read integer values do NextInt
		System.out.println("The student age is "+age);
	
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

