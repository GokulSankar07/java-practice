//Array is a data structure that store data of similar type in a sequential manner
// To find the average mark of student in a class
public class Intro {
    public static void main(String[] args) {
        int[] marks = new int[10];
        //[] - Denotes the existance of an array marks
        marks[0]=89;
        marks[1]=86;
        System.out.println(marks[1]);
        System.out.println(marks[9]); // result=0
        System.out.println(marks); // provide my memory address

        int[] ages = {29,21,20,23};
        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);

        String[] arr = new String[5];

        arr[0]="Tony";
        arr[1]="Tom";
        System.out.println(arr[0]);
        System.out.println(arr[1]);
    }
}
