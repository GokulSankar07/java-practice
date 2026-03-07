interface teacher{
    void teach();
}

class teaching implements  teacher{
    public void teach(){
        System.out.println("Teaching");
    }       
}

public class Interface1 {
    public static void main(String[] args) {
        teacher t = new teaching();
        t.teach();
    }
}