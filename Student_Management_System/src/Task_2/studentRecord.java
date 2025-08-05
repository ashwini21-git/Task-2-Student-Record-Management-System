package Task_2;
import java.util.ArrayList;
import java.util.Scanner;

public class studentRecord {
	
	
	    private ArrayList<studentData> studentList;
	    private Scanner scanner;

	    public studentRecord() 
	    {
	        studentList = new ArrayList<>();
	        scanner = new Scanner(System.in);
	    }
	    public void addStudent() 
	    {
	        System.out.print("Enter Student ID: ");
	        int id = scanner.nextInt();
	        scanner.nextLine(); 
	        System.out.print("Enter Student FullName: ");
	        String fullName = scanner.nextLine();
	        System.out.print("Enter Student Marks: ");
	        double marks = scanner.nextDouble();
	        scanner.nextLine(); 
	        System.out.print("Enter Student Grade: ");
	        String grade = scanner.nextLine();
	       

	        studentList.add(new studentData(id, fullName, marks,grade));
	        System.out.println("Student Record Added Successfully.");
	    }

	    public void viewStudent() 
	    {
	        if (studentList.isEmpty())
	        {
	            System.out.println("No students record to display.");
	            return;
	        }
	        for (studentData student : studentList)
	        {
	            System.out.println(student);
	        }
	    }

	    public void updateStudent()
	    {
	        System.out.print("Enter ID of student to update: ");
	        int idToUpdate = scanner.nextInt();
	        scanner.nextLine(); 

	        for (studentData student : studentList) 
	        {
	            if (student.getId() == idToUpdate) 
	            {
	                System.out.print("Enter new name (leave blank to keep current): ");
	                String newName = scanner.nextLine();
	                if (!newName.isEmpty())
	                {
	                    student.setName(newName);
	                }

	                System.out.print("Enter new marks (enter -1 to keep current): ");
	                double newMarks = scanner.nextDouble();
	                if (newMarks != -1)
	                {
	                    student.setMarks(newMarks);
	                }
	                scanner.nextLine(); 
	                System.out.println("Student record updated successfully.");
	                return;
	            }
	        }
	        System.out.println("Student with ID " + idToUpdate + " not found.");
	    }

	    public void deleteStudent() 
	    {
	        System.out.print("Enter ID of student to delete: ");
	        int idToDelete = scanner.nextInt();
	        scanner.nextLine(); 

	        boolean removed = studentList.removeIf(student -> student.getId() == idToDelete);
	        if (removed) 
	        {
	            System.out.println("Student Record deleted successfully.");
	        } 
	        else 
	        {
	            System.out.println("Student with ID " + idToDelete + " not found.");
	        }
	    }

	    public static void main(String[] args)
	    {
	        studentRecord record = new studentRecord();
	        int choice;
	        do {
	            System.out.println("\nStudent Management System Menu:");
	            System.out.println("1. Add Student Record");
	            System.out.println("2. View Students Record");
	            System.out.println("3. Update Student Record");
	            System.out.println("4. Delete Student Record");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            choice = record.scanner.nextInt();
	            record.scanner.nextLine(); 

	            switch (choice) 
	            {
	                case 1:
	                	record.addStudent();
	                    break;
	                case 2:
	                	record.viewStudent();
	                    break;
	                case 3:
	                	record.updateStudent();
	                    break;
	                case 4:
	                	record.deleteStudent();
	                    break;
	                case 5:
	                    System.out.println("Exiting system.");
	                    break;
	                default:
	                    System.out.println("Invalid choice.");
	            }
	        } 
	        while (choice != 5);
	        record.scanner.close();
	    }
}
