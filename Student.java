//Define a class Student that implements interface name Students
public class Student implements Students{

    //Define the variable
    //private because no any other class can access it
    private String department;
    private int year;
    private String division;
    private int rollNo;
    private String name;
    private long mobileNo;
    private String gmail;

    //Define a constructor to initialized the students data
    public Student(int rollNo, String name, String department, int year, String division, long mobileNo, String gmail) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.year = year;
        this.division = division;
        this.mobileNo = mobileNo;
        this.gmail = gmail;
    }


    //Calls the show function to shoe the students details
    public void show() {
        System.out.println("----------Student Details----------");
        System.out.println("College : R H Sapat COE");
        System.out.println("Department : " + department);
        System.out.println("Division : " + division);
        System.out.println("Year : "+ year);
        System.out.println("Roll No : " + rollNo);
        System.out.println("Name : " + name);
        System.out.println("Mobile No : " + mobileNo);
        System.out.println("Gmail : " + gmail);
        System.out.println("----------x-----x----------");
    }
}
