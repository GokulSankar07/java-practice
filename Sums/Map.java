import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Map {
    public static void main(String[] args) {

        List<Integer> num = Arrays.asList(2, 3, 5, 6, 7, 8);

        List<Integer> numSquare = num.stream()
                                     .map(n -> n * n)
                                     .collect(Collectors.toList());


        List<Integer> numEven = num.stream()
                                       .filter(n -> n % 2 == 0)
                                       .collect(Collectors.toList());


        List<Integer> numSum = num.stream()
                                       .reduce((a, b) -> a + b)
                                       .stream()
                                       .collect(Collectors.toList());

        System.out.println(num);
        System.out.println(numSquare);
        System.out.println(numEven);
        System.out.println(numSum); 
    }
}
