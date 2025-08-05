class Animal {
    private String name;

    Animal(){
        System.out.println("Animal No Parameterized Constructor invoked...!");
    }

    public Animal(String name){
        this();
        System.out.println("Animal Parameterized Constructor invoked...");
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void eat(){
        System.out.println("My Dog is "+name);
        System.out.println("My Dog is eating");
    }

    void makeNoise(){
        System.out.println(name+" Dog is making noise");
    }

    void sleep(){
        System.out.println(name+" Dog is sleeping");
    }

    void roam(){
        System.out.println("Roaming...!");
    }


}
