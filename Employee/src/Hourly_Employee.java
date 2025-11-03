public class Hourly_Employee extends Employee implements Displayable {
    double Houre_Rate;
    int Numbuber_Of_Hours;


    public Hourly_Employee() {
    }

    public Hourly_Employee(String name, int SSN, String address, double houre_Rate, int numbuber_Of_Hours) {
        super(name, SSN, address);
        Houre_Rate = houre_Rate;
        Numbuber_Of_Hours = numbuber_Of_Hours;

    }

    public double getHoure_Rate() {
        return Houre_Rate;
    }

    public void setHoure_Rate(double houre_Rate) {
        Houre_Rate = houre_Rate;
    }

    public int getNumbuber_Of_Hours() {
        return Numbuber_Of_Hours;
    }

    public void setNumbuber_Of_Hours(int numbuber_Of_Hours) {
        Numbuber_Of_Hours = numbuber_Of_Hours;
    }

    @Override
    public void Display_All_Details() {
        System.out.println(super.toString());
        System.out.println(toString());

    }

    @Override
    public void Display_Earning() {
        System.out.println(earning());

    }

    @Override
    public double earning() {
        return (Houre_Rate * Numbuber_Of_Hours);
    }

    @Override
    public String toString() {


        return "Employee Type : " + "Hourly_Employee { " +
                "Houre_Rate=" + Houre_Rate +
                ", Numbuber_Of_Hours=" + Numbuber_Of_Hours +
                '}';
    }
}
