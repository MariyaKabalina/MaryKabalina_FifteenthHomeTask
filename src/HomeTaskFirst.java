import java.util.*;

public class HomeTaskFirst {
    public static void main(String[] args) {
        System.out.println("Введите строку, состоящую из чисел: ");
        Scanner scanner = new Scanner(System.in);
        String lineOfNumbers = scanner.nextLine();

        Set<Integer> resultOfNumbers = new LinkedHashSet<>();

        String[] numbers = lineOfNumbers.split(",");

        for (String numberString : numbers) {
            numberString = numberString.trim();
            if (!numberString.isEmpty()) {
                int number = Integer.parseInt(numberString);
                resultOfNumbers.add(number);

            }
        }
        System.out.println(resultOfNumbers);
    }
}