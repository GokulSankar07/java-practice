public class Armstrong {
    public static void main(String[] args) {
        int x = 153;
        int y = x;
        int sum = 0;
        do {
            int digit = y % 10;
            sum = sum + digit * digit * digit;
            y = y / 10;
        } while (y > 0);
        if (sum == x) {
            System.out.println(x + " is an Armstrong number.");
        } else {
            System.out.println(x + " is not an Armstrong number.");
        }
    }
}
