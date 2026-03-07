class details{
	int number;
	char initial;
    details(int num,char let){
        number=num;
        initial=let;
        System.out.println("This is Working");
    }

}

public class Constructor{
	public static void main(String[]agrs) {
	details obj= new details(14,'s'); 
	System.out.println(obj.number);
	System.out.println(obj.initial);
}
}

