public class Employee {

    private String employeeName;
    private String employeeDesignation;
    private long employeeSalary;
    private String employeeDOB;
    private String employeeAddress;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if(age>100){
            System.out.println("Not Allowed");
        }
        else{
            this.age = age;
        }
    }

    private int age;

    public Employee(String employeeName, String employeeDesignation, long employeeSalary, String employeeDOB, String employeeAddress,int age) {
        this.employeeName = employeeName;
        this.employeeDesignation = employeeDesignation;
        this.employeeSalary = employeeSalary;
        this.employeeDOB = employeeDOB;
        this.employeeAddress = employeeAddress;
        this.age=age;
    }
    public Employee(){

    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmployeeDesignation() {
        return employeeDesignation;
    }

    public void setEmployeeDesignation(String employeeDesignation) {
        this.employeeDesignation = employeeDesignation;
    }

    public long getEmployeeSalary() {
        return employeeSalary;
    }

    public void setEmployeeSalary(long employeeSalary) {
        this.employeeSalary = employeeSalary;
    }

    public String getEmployeeDOB() {
        return employeeDOB;
    }

    public void setEmployeeDOB(String employeeDOB) {
        this.employeeDOB = employeeDOB;
    }

    public String getEmployeeAddress() {
        return employeeAddress;
    }

    public void setEmployeeAddress(String employeeAddress) {
        this.employeeAddress = employeeAddress;
    }

    public void displayEmployeeDetails(){
        System.out.println("Employee Name: "+employeeName);
        System.out.println("Employee Designation: "+employeeDesignation);
        System.out.println("Employee Salary: "+employeeSalary);
        System.out.println("Employee DOB: "+employeeDOB);
        System.out.println("Employee Address: "+employeeAddress);
        System.out.println("Employee Age: "+age);
    }

    public void displayEmployeeDetail(){
        System.out.println("Employee Name: "+getEmployeeName());
        System.out.println("Employee Designation: "+getEmployeeDesignation());
        System.out.println("Employee Salary: "+getEmployeeSalary());
        System.out.println("Employee DOB: "+getEmployeeDOB());
        System.out.println("Employee Address: "+getEmployeeAddress());
        System.out.println("Employee Age: "+age);
    }

    public void switchCaseStatement(int i){

//        switch(i){
//            case 10:
//                System.out.println("Ten");
////                break;
//            case 20:
//                System.out.println("Twenty");
////                break;
//            case 30:
//                System.out.println("thirty");
//                break;
//            case 40:
//                System.out.println("Forty");
//                break;
//            default:
//                System.out.println("Default Number");
//        }
        switch(i){
            case 0:
                System.out.println("Even");break;
            case 1:
                System.out.println("odd");break;
        }
    }

    public void printEmployeeNameNoOfTimes(int numberOfTimes){
        for(int i=1;i<numberOfTimes;++i){
            System.out.println(i+"."+this.employeeName);
        }

        int i=1;
        do{
            System.out.println(i+"."+this.employeeName);
        }while(i>numberOfTimes);
    }



}
