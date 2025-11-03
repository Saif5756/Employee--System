

public abstract class Employee {
    String name;
    int SSN;
    String address;

    public Employee() {
    }

    public Employee(String name, int SSN, String address) {
        this.name = name;
        this.SSN = SSN;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSSN() {
        return SSN;
    }

    public void setSSN(int SSN) {
        this.SSN = SSN;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }





    public abstract double earning();

    @Override
    public String toString() {
        System.out.println("_____________________");
        System.out.println();
        return "Employee {" +
                "Name='" + name + '\'' +
                ", SSN=" + SSN +
                ", Address='" + address + '\'' +
                '}';

    }
}
