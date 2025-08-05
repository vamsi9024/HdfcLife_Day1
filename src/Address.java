public class Address {
    private String city;
    private String state;
    private int pin;

    public Address(){
//        System.out.println("Address No Parameterized Constructor Invoked ");
    }

    public Address(String state, String city,int pin) {
//        System.out.println("Address Parameterized Constructor Invoked ");
        this.state = state;
        this.city = city;
        this.pin=pin;
    }

    public String toString(){
        return getCity()+"|"+getState()+"|"+getPin();
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getPin() {
        return pin;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }
}
