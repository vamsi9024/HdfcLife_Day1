public class Person {

    private String name;
    private int age;
    private Address address;

    public Person(){
//        System.out.println("Person No Parameterized Constructor Invoked ");

    }

    public Person(String name,int age,Address address)
    {
//        System.out.println("Person Parameterized Constructor Invoked ");
        this.name=name;
        this.age=age;
        this.address=address;
    }

    public void displayInfo(){
        System.out.println("---Person Info---");
        System.out.println("Name: "+getName());
        System.out.println("age: "+getAge());
        System.out.println("Address: "+getAddress());
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
