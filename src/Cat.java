public class Cat extends Animal{

    public Cat(String name){
//        super(name);
        System.out.println("Cat Parameterized Constructor invoked...");
    }

    public Cat(){
        System.out.println("Cat No Parameterizdd constructor invoked...");
//        super();
    }

    public void jump(){
        System.out.println(getName()+" is jumping");
    }
}
