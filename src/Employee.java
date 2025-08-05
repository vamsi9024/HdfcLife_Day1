public class Employee extends Person{
    private int empCode;
    private String designation;
    private float salary;

    public Employee(){
//        System.out.println("Employee No Parameterized Constructor Invoked ");
    }

    public Employee(int empCode, String designation, float salary) {
        this.empCode = empCode;
        this.designation = designation;
        this.salary = salary;
    }

    public Employee(String name, int age, Address address, int empCode, String designation, float salary) {
        super(name, age, address);
//        System.out.println("Employee Parameterized Constructor Invoked ");
        this.empCode = empCode;
        this.designation = designation;
        this.salary = salary;
    }

    public void applyForLeave(){
        System.out.println();
        System.out.println("Requesting for Leave, due to Emergency \n Regards,\n"+getName());
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("EmpCode: "+getEmpCode());
        System.out.println("Designation: "+getDesignation());
        System.out.println("Salary: "+getSalary());
    }

    public int getEmpCode() {
        return empCode;
    }

    public void setEmpCode(int empCode) {
        this.empCode = empCode;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }
}
