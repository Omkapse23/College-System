import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Getting full college data
        Map<String, Map<Integer, Map<String, Map<Integer, Student>>>> college = CollegeData.getCollege();


        //created the try catch block
        try{
            System.out.println("==========R H Sapat COE==========");
            
            System.out.print("Enter the Department(Computer/Mechanical/Civil/Electrical/E&TC) : ");
            String dept = sc.nextLine();

            System.out.print("Enter the year of student(1st / 2nd / 3rd / 4th) : ");
            int year = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter the Division(A / B) : ");
            String div = sc.nextLine();

            System.out.print("Enter the Roll Number : ");
            int roll = sc.nextInt();

            //created student object to get dept, div, roll from college
            Student s = college.get(dept).get(year).get(div).get(roll);

            //apply conditions
            if(s == null) {
                System.out.println("Student not fount");
            } else {
                s.show();
            }
        } catch (Exception e){
            System.out.print("Error : " + e.getMessage());
        }
    }
}
