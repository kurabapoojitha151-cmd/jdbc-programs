import java.sql.*;
import java.util.Scanner;
public class InactiveRecords {
    public static void main(String[] args){ 
        Scanner sc = new Scanner(System.in);
        String url="jdbc:mysql:localhost://3306/college_stud";
        String username="root";
        String password="Admin@123";
        try{
            Connection con= DriverManager.getConnection(url,username,password);
            System.out.println("Database connected Sucessfully!!!");
            System.out.println("Enter Student_ID:");
            int id=sc.nextInt();
            System.out.println("Enter student_name:");
            String name = sc.nextLine();
            System.out.println("Enter department:");
            String department=sc.nextLine();
            System.out.println("Enter gender");
            String gender=sc.nextLine();
            System.out.println("Enter marks:");
            int marks=sc.nextInt();
            String query=Insert values Student2 values(?,?,?,?,?)";
            



        }


    }



    
}
