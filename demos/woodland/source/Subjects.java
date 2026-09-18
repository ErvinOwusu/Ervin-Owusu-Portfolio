// SUBJECT CLASS - The subject class contains are instance variables, methods, adn constructors for accessing class information
// Located in if (start == 1) of main method

public class Subjects {
    
    private String name;
    private String type;
    private String teacher;
    private int grade;
    
    public Subjects(String name, String type, String teacher, int grade)
    {
        this.name = name;
        this.type = type;
        this.teacher = teacher;
        this.grade = grade;
    }
    
    public Subjects(String name, String type, String teacher)
    {
        this.name = name;
        this.type = type;
        this.teacher = teacher;
        this.grade = 0;
    }
    
    public String getName()
    {
        return name;
    }
    public String getType()
    {
        return type;
    }
    public String getTeacher()
    {
        return teacher;
    }
    public int getGrade()
    {
        return grade;
    }
}