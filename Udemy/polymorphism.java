class Animal{
    public void sound(){
        System.out.println("Animal make different sound");
    
    }
    class Dog extends Animal{
        public void sound(){
            System.out.println("Barks");
        }
    }
    class Frog extends Animal{
        public void sound(){
            System.out.println("Calling sound method of parent class");
            super.sound();
            System.out.println("croak");
        }
    }
}
public class polymorphism { 
    public static void main(String[] args) {
Animal animal  = new Animal();
animal.sound();

animal = new Dog();
animal.sound();

animal = new Frog();
animal.sound();
    }
}
