package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.Student;
public class StudentService {
	ArrayList<Student> list = new ArrayList<>();
	Scanner sc = new Scanner(System.in);
	

	public void addStudent() {
		System.out.print("enter id: ");
		int id =sc.nextInt();
		sc.nextLine();
		
		System.out.print("Enter Name: ");
		String name =sc.nextLine();
		
		System.out.print("Enter age: ");
		int age = sc.nextInt();
		
		Student s = new Student(id,name,age);
		list.add(s);
		System.out.println("Student Added Successfully");
		
	}  
	public void viewStudent() {
		if(list.isEmpty()) {
			System.out.println("No Students Found");
			return;
		}
		for(Student s:list) {
			s.display();
		}
	}
	
	public void updateStudent() {
		int id = sc.nextInt();
		boolean found = false;
		
		for(Student s: list) {
			if(s.getId() == id) {
				sc.nextLine();
				
				System.out.print("Enter the new name: ");
				String name = sc.nextLine();
				
				System.out.print("Enter the new Age: ");
				int age = sc.nextInt();
				
				s.setName(name);
				s.setAge(age);
				
				System.out.print("Studnet update successfully");
				found = true;
			}
		}
		if(!found) {
			System.out.print("Student not found");
			
		}
	}
	
	public void deleteStudent() {
		System.out.print("Enter Student id to delete");
		int id = sc.nextInt();
		boolean found = false;
		
		for(Student s: list) {
			if(s.getId() == id) {

                list.remove(s);

                System.out.println("Student Deleted Successfully");

                found = true;

                break;
            }
        }

        if (!found) {

            System.out.println("Student Not Found");
        }
	}
	public void searchStudent() {

        System.out.print("Enter Student ID to Search : ");

        int searchId = sc.nextInt();

        boolean found = false;

        for (Student s : list) {

            if (s.getId() == searchId) {

                s.display();

                found = true;

                break;
            }
        }

        if (!found) {

            System.out.println("Student Not Found");
        }
    }

}
