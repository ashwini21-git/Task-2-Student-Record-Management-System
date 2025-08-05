package Task_2;

public class studentData {

	
	    private int id;
	    private String fullName;
	    private double marks;
	    private String grade;

	    public studentData(int id, String fullName, double marks,String grade) 
	    {
	        this.id = id;
	        this.fullName = fullName;
	        this.marks = marks;
	        this.grade=grade;
	    }
	    public int getId() 
	    {
	        return id;
	    }

	    public String getName() 
	    {
	        return fullName;
	    }

	    public double getMarks() 
	    {
	        return marks;
	    }
	    public String getGrade() 
	    {
	    	return grade;
	    }
	    public void setName(String name) 
	    {
	        this.fullName = name;
	    }

	    public void setMarks(double marks) 
	    {
	        this.marks = marks;
	    }
	    public void setGrade(String grade) 
	    {
	        this.grade = grade;
	    }

	    @Override
	    public String toString() 
	    {
	        return "ID: " + id + ", Name: " + fullName + ", Marks: " + marks + ",Grade: " + grade;
	    }
	}

