package com.emma;

public class StudentApp {
	private String studentId;
	private int age;
	private String name;
	
	public StudentApp(String studentId, String name, int age) {
		this.studentId = studentId;
		this.name = name;
		this.age = age;	
	}
	public void showStudent() {
		System.out.println("Student Id = " + studentId);
		System.out.println("Student name = " + name);
		System.out.println("Student age = " + age);
	}

	public static void main(String[] args) {
		StudentApp studentApp = new StudentApp("25001","Tom",25);
		studentApp.showStudent();
	}

}
