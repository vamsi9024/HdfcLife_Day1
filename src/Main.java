//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        Employee e=new Employee("vamsi","Backend",50000,"22/11/2003","Andhra Pradesh");
//        e.displayEmployeeDetails();

        Employee e=new Employee();
        e.setEmployeeName("Vamsi Krishna");
        e.setEmployeeDesignation("Java Developer");
        e.setEmployeeSalary(50000);
        e.setEmployeeDOB("22/11/2003");
        e.setEmployeeAddress("Tadipatri, Ananthapur ,Andhra Pradesh");
        e.setAge(34);

        e.displayEmployeeDetail();

        e.switchCaseStatement(10);

        e.printEmployeeNameNoOfTimes(5);

    }
}