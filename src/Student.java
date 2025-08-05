public class Student extends Person{

    private int rollNo;
    private String grade;

    public Student(){
//        System.out.println("Student No Parameterized Constructor Invoked ");

    }

    public Student(int rollNo, String grade) {
        this.rollNo = rollNo;
        this.grade = grade;
    }

    public Student(String name, int age, Address address, int rollNo, String grade) {
        super(name, age, address);
//        System.out.println("Student Parameterized Constructor Invoked ");
        this.rollNo = rollNo;
        this.grade = grade;
    }

    @Override
    public void displayInfo(){
        super.displayInfo();
        System.out.println("RollNo: "+getRollNo());
        System.out.println("Grade: "+getGrade());
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }
}
