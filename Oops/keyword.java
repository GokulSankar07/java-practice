class keyword{
    public static void main(String[] args) {
        Daughter1 D = new Daughter1();
        System.out.println(D.gender);
        System.out.println(father1.age);
        D.print();
    }
}
class father1 {
    char gender = 'M';
    static int age = 35;
    
    void print(){
    // static keyword is used to call a member of a class without creating a object        
    System.out.println("Parent Class");
    }
}

class Daughter1 extends father1 {
char gender = 'F';

        void print(){
        System.out.println("Child Class");
        super.print();
        //Super is used to class the member of a parent class 
        }
}
//Variables defined using final their values can not be changed
//Method declared with final can not be overiden 
