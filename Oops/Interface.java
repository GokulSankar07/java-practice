//Interface is used to carry out multiple inheritance 
interface Father{
abstract void call();
abstract void talk();
//clas under interference should be a abstract function
    }
    interface Mother {
        abstract void call();
        abstract void talk();}

//Instead of extend we have to give implement for interface
public class Interface implements Father,Mother{
    
    public void call(){
    System.out.println("Is Calling");
    }
    public void talk(){
    System.out.println("Is Talking");
    }       
        public static void main(String[] args) {
            Interface inte = new Interface();
            inte.call();
            inte.talk();
        }
}
