class Cake extends Thread{
 public void run() {
    System.out.println("Mixing Ingrediant for cake");
    System.out.println("Baking cake");
    System.out.println("Decorating cake");
    }
}
public class ThreadBaking {
    public static void main(String[] args) {
        int cakeCount = 4;
        for(int i=0; i<cakeCount; i++){
            Cake c = new Cake();
            c.start();
        }
    }  
}
