package calc;

import java.util.*;

public class SRMN {
	public static void main(String[] args) {
		int innput;
		System.out.println("Welcome to the \"STUDENT RECORD MANAGEMENT SYSTEM\"");
		Scanner scan = new Scanner(System.in);
		boolean process = true;
		ArrayList<Object> list = new ArrayList<Object>();
		while(process) {
		try {
			System.out.println(
					"What operation do you want to perform \npress\n1 to add \n2 to View \n3 to Update \n4 to Delete");
			int operation = scan.nextInt();
			if (operation == 1) {    
				System.out.println("Give me Student \"ID\" :");
				String id = scan.next();
				System.out.println("Give me Student \"Name\" :");
				String name = scan.next();
				System.out.println("Give me Student \"Marks\" :");
				double mark = scan.nextDouble();
				Student stu = new Student();
				stu.setId(id);
				stu.setName(name);
				stu.setMarks(mark);
				list.add(stu);
			} else if (operation == 2) {
				System.out.println(
						"\npress 1 to view all student details \npress 2 to view only selective student details");
				int input = scan.nextInt();
				if (input == 1 ) {
					for(int i =0;i<list.size();i++) {
						System.out.println("Student - "+(i+1)+"\n"
								            +"Student ID : "+((Student) list.get(i)).getId()+"\n"
								            +"Student Name : "+((Student) list.get(i)).getName()+"\n"
								            +"Student Marks : "+((Student) list.get(i)).getMarks());
					}
				}
					else if(input == 2) {
						System.out.println("Enter the student Id to view ");
						String  student_id = scan.next();
						System.out.println(list.size());
						for(int i=0;i<list.size();i++) {
							if(((Student) list.get(i)).getId().equals(student_id)) {
								System.out.println("Student ID : "+((Student) list.get(i)).getId()+"\n"
							            +"Student Name : "+((Student) list.get(i)).getName()+"\n"
							            +"Student Marks : "+((Student) list.get(i)).getMarks());	
				}
							}
						
					}
					
			} else if (operation == 3) {
                    System.out.println("Want to UPDATE please enter STUDENT ID");
                    String student_ID=scan.next();
                    for(int i =0;i<list.size();i++) {
                    	if(((Student) list.get(i)).getId().equals(student_ID)) {
                    		System.out.println("Please Enter all the Details Again To Udate new Details for Student ID :"+student_ID);
                    		System.out.println("Give me new Student \"ID\" :");
                    		((Student) list.get(i)).setId(scan.next());
                    		System.out.println("Give me new Student \"Name\" :");
                    		((Student) list.get(i)).setName(scan.next());
                    		System.out.println("Give me new Student \"Marks\" :");
                    		((Student) list.get(i)).setMarks(scan.nextDouble());
                    	}
                    }
			} else if (operation == 4) {
				System.out.println("Enter the student Id to remove ");
				String  student_id = scan.next();
				for(int i=0;i<list.size();i++) {
					if(((Student) list.get(i)).getId().equals(student_id)) {
						list.remove(i);
					}
				}
			}
		} catch (Throwable t) {
			t.printStackTrace();
		}
		System.out.println("IF you want to continue process press \"YES\" Otherwise to stop press \"NO\"");
	    String value =scan.next();
		if(value.equals("YES")) {
			process = true;
		}else if(value.equals("NO")) {
			process = false;
		}else {
			System.out.println("Enter data format is not correct, we are taking you to the process agains, Plz enter the correct format ");
		}
		}
		System.out.println("THANK YOU SEE YOU SOON");
	}

}

//Student Record Management System - SRMS
class Student{
	/*
	 * ArrayList<Object> list = new ArrayList<>(); ArrayList<Object> student = new
	 * ArrayList<>();
	 */	
	private String id; 
	private String name;
	private double marks;
	public void setId(String id) {
		this.id=id;
	}
	public String getId() {
		return id;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setMarks(double marks) {
		this.marks=marks;
	}
	public double getMarks() {
		return marks;
	}
	
}