import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Department d1 = new Department(1, "information");
        Salaried_Employee s1 = new Salaried_Employee("Ahmed", 12314, "Egypt", 10000, 200, 100);
        d1.Add_Employee(s1);
        Hourly_Employee H1 = new Hourly_Employee("Omar", 1231, "Egypt", 50, 5);
        d1.Add_Employee(H1);
        Commission_Employee C1 = new Commission_Employee("Mohamed", 1231, "Egypt", 540, 504);
        d1.Add_Employee(C1);
        System.out.println();
        System.out.println("Employee Count: " + d1.Get_Employee_Count());
        System.out.println("_____________________");
        System.out.println();
        System.out.println("Details Employee :");
        d1.Print_All_Details();


    }
}