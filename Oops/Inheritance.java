public class Inheritance {
    public static void main(String[] args) {
    Mother obj = new Mother();
    System.out.println(obj.gender);
    
    Uncle obj1 = new Uncle();
    System.out.println(obj1.gender);
    }
}
class Father{
    char gender = 'M';

}

class Grandfather{
    char gender='M';
    }


class Mother extends Grandfather{
    char gender = 'F'; //overiding method
}

class Uncle extends Grandfather{
    char gender = 'M';
}




