import java.util.Scanner;

public class RecursiveProduct {

    public static int product(int[] numbers, int index) {
        if (index == numbers.length) {
            return 1;
        }

        return numbers[index] * product(numbers, index + 1);
    }

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int[] numbers = new int[5];

            for (int i = 0; i < 5; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }

            int result = product(numbers, 0);

            System.out.println("The product of the five numbers is: " + result);
        }
    }
}