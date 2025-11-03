public class Base_Plus_Commission_Employee extends Commission_Employee {
    double Base;

    public double getBase() {
        return Base;
    }

    public void setBase(double base) {
        Base = base;
    }
    @Override
    public double earning (){
        return Base+super.earning();
    }
    @Override
    public void Display_Earning(){
        System.out.println("Earning = "+ earning());

    }
    @Override
    public void Display_All_Details(){
        super.Display_All_Details();
        Display_Earning();
    }
}
