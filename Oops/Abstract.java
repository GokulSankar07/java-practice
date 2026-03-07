abstract class Computer{
    abstract void turnOff(); // This method can not be modified
    void turnOn(){
        System.out.println("Turning On ");
    }
}
class HP extends Computer
{
    void turnOff(){ //hence we are calling the method here to be accessible
        // this is over write
        System.out.println("Turning Off");
    }
}
class Abstract {
    public static void main(String[] args) {
    // Abstract is simply a data hiding 
    HP obj= new HP();
    obj.turnOn();  

HP obj1 = new HP();
obj1.turnOff();
    } 
}
