public class Commission_Employee extends Employee implements Displayable {
    double Gross_Sales;
    double Commission_Rate;

    public Commission_Employee() {
    }

    public Commission_Employee(String name, int SSN, String address, double gross_Sales, double commission_Rate) {
        super(name, SSN, address);
        Gross_Sales = gross_Sales;
        Commission_Rate = commission_Rate;
    }

    public double getGross_Sales() {

        return Gross_Sales;
    }

    public void setGross_Sales(double gross_Sales) {
        Gross_Sales = gross_Sales;
    }

    public double getCommission_Rate() {
        return Commission_Rate;
    }

    public void setCommission_Rate(double commission_Rate) {
        Commission_Rate = commission_Rate;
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
        return (Gross_Sales * Commission_Rate);
    }

    @Override
    public String toString() {


        return "Employee Type : " + "Commission_Employee { " +
                "Gross_Sales=" + Gross_Sales +
                ", Commission_Rate=" + Commission_Rate +
                '}';
    }
}
