package Demo;

import java.util.*;

public class Student {
	
	private int id;
	private String name;
	private List<String> skills;
	private Set<String> departments;
	private Map<String,String> books;
	
	Student(){ System.out.println("Default Constructor"); }
	
	Student(int id)
	{ 
		this.id = id;
	}
	
	Student(String name)
	{
		this.name = name;
	}
	
	Student(List<String> skills)
	{
		this.skills = skills;
	}
	
	Student(Set<String> departments)
	{
		this.departments = departments;
	}
	
	Student(Map<String,String> books)
	{
		this.books = books;
	}
	
	Student(int id, String name, List<String> skills, Set<String> departments, Map<String,String> books)
	{
		this.id = id;
		this.name = name;
		this.skills = skills;
		this.departments = departments;
		this.books = books;
	}
	
	
	public void viewdetails()
	{
		System.out.println("Id = "+id);
		System.out.println("Name = "+name);
		System.out.println("Skills = "+skills);
		System.out.println("Departments = "+departments);
		System.out.println("Books = "+books);
	}
}


