public class Classes {
    
    private String name;
    private String teacher;
    private int duration;
    
    public Classes(String name, String teacher, int duration)
    {
        this.name = name;
        this.teacher = teacher;
        this.duration = duration;
    }
    public Classes(String name, String teacher)
    {
        this.name = name;
        this.teacher = teacher;
        this.duration = duration;
        duration = 0;
    }
    
    public String getName()
    {
        return name;
    }
    public String getTeacher()
    {
        return teacher;
    }
    public int getDuration()
    {
        return duration;
    }
    public void setDuration(int duration)
    {
        this.duration = duration;
    }
    
    public String toString()
    {
        return name.toUpperCase() + ", " + teacher;
    }
    
    public static void printSchedule(Classes[] arr, int lunch)
    {
        if (lunch == 2)
        {
            System.out.println(arr[0] + ", 7:35 - 8:55");
            System.out.println(arr[1] + ", 9:00 - 10:20");
            System.out.println("Advisory, 10:25 - 10:45");
            System.out.println(arr[2] + ", 10:50 - 11:30");
            System.out.println("Lunch, 11:33 - 11:58");
            System.out.println(arr[2] + ", 12:00 - 12:40");
            System.out.println(arr[3] + ", 12:45 - 2:05");
        }
        else if (lunch == 1)
        {
            System.out.println(arr[0] + ", 7:35 - 8:55");
            System.out.println(arr[1] + ", 9:00 - 10:20");
            System.out.println("Advisory, 10:25 - 10:45");
            System.out.println("Lunch, 10:50 - 11:15");
            System.out.println(arr[2] + ", 11:20 - 12:40");
            System.out.println(arr[3] + "12:45 - 2:05");
        }
        else if (lunch == 3)
        {
            System.out.println(arr[0] + ", 7:35 - 8:55");
            System.out.println(arr[1] + ", 9:00 - 10:20");
            System.out.println("Advisory, 10:25 - 10:45");
            System.out.println(arr[2] + ", 10:50 - 12:10");
            System.out.println("Lunch, 12:15 - 12:40");
            System.out.println(arr[3] + ", 12:45 - 2:05");
        }
    }
}