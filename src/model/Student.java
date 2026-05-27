package model;

public class Student {
	
	private int id;
	private String name;
	private int age;


	public Student(int id, String name, int age) {
		
		this.setId(id);
		this.setName(name);
		this.setAge(age);
	}


	public int getAge() {
		return age;
	}


	public void setAge(int age) {
		this.age = age;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public void display() {
		System.out.println("========================");
		
		System.out.println("ID : "+id);
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("========================");
	}
}

