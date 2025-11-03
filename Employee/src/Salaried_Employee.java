public class Salaried_Employee extends Employee implements Displayable {
    double Salary, Bonus, Deductions;

    public Salaried_Employee() {
    }

    public Salaried_Employee(String name, int SSN, String address, double salary, double bonus, double deductions) {
        super(name, SSN, address);
        Salary = salary;
        Bonus = bonus;
        Deductions = deductions;
    }

    public double getSalary() {
        return Salary;
    }

    public void setSalary(double salary) {
        Salary = salary;
    }

    public double getBonus() {
        return Bonus;
    }

    public void setBonus(double bonus) {
        Bonus = bonus;
    }

    public double getDeductions() {
        return Deductions;
    }

    public void setDeductions(double deductions) {
        Deductions = deductions;
    }

    @Override
    public double earning() {
        return (Salary+Bonus-Deductions);
    }

    @Override
    public void Display_Earning() {
        System.out.println(earning());
    }

    @Override
    public void Display_All_Details() {
        System.out.println(super.toString());
        System.out.println(toString());

    }

    @Override
    public String toString() {
        return"Employee Type : "+"Salaried_Employee {" +
                "Salary=" + Salary +
                ", Bonus=" + Bonus +
                ", Deductions=" + Deductions +
                '}';


    }
}
