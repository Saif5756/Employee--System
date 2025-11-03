import java.util.ArrayList;
import java.util.Scanner;

public class Department {
    int dno;
    String dname;
    ArrayList<Employee> emplist;

    public Department() {
    }

    public Department(int dno, String dname) {
        this.dno = dno;
        this.dname = dname;
        emplist = new ArrayList<Employee>();
    }

    public int getDno() {
        return dno;
    }

    public void setDno(int dno) {
        this.dno = dno;
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname;
    }

    public void Add_Employee(Employee e) {
        emplist.add(e);
    }

    public void Remove_Employee(int idx) {
        emplist.remove(idx);
    }

    public int Get_Employee_Count() {
        return emplist.size();

    }

    public void Print_Basic_Data() {
        for (int i = 0; i < emplist.size(); i++) {
            System.out.println(emplist.get(i).getSSN() + "" + emplist.get(i).getName() + "" + emplist.get(i).getAddress());
        }

    }

    public void Print_All_Details() {
        for (int i = 0; i < emplist.size(); i++) {
            if (emplist.get(i) instanceof Salaried_Employee)
                ((Salaried_Employee) emplist.get(i)).Display_All_Details();

            if (emplist.get(i) instanceof Hourly_Employee)
                ((Hourly_Employee) emplist.get(i)).Display_All_Details();

            if (emplist.get(i) instanceof Commission_Employee)
                ((Commission_Employee) emplist.get(i)).Display_All_Details();
        }
    }
}
