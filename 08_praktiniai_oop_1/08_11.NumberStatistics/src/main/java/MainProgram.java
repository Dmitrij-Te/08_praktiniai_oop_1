
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Statistics sumOfUserInput = new Statistics();
        Statistics sumOfEvenNumbers = new Statistics();
        Statistics sumOfOddNumbers = new Statistics();
        int input = 0;
        System.out.println("Enter numbers:");
        while (true){
            input = Integer.parseInt(scanner.nextLine());
            if(input == -1) {
                break;
            }
            sumOfUserInput.addNumber(input);
            if(input % 2 == 0){
                sumOfEvenNumbers.addNumber(input);
            } else{
                sumOfOddNumbers.addNumber(input);
            }
        }
        System.out.println("Sum: " + sumOfUserInput.sum());
        System.out.println("Sum of even numbers: " + sumOfEvenNumbers.sum());
        System.out.println("Sum of odd numbers: " + sumOfOddNumbers.sum());

        // you can write test code here
        // however, remove all unnecessary code when doing the final parts of the exercise

        // In order for the tests to work, the objects must be created in the
        // correct order in the main program. First the object that tracks the total
        // sum, secondly the object that tracks the sum of even numbers, 
        // and lastly the one that tracks the sum of odd numbers!
        Statistics statistics = new Statistics();
        statistics.addNumber(3);
        statistics.addNumber(5);
        statistics.addNumber(1);
        statistics.addNumber(2);
        System.out.println("Count: " + statistics.getCount());
        System.out.println("Sum: " + statistics.sum());
        System.out.println("Average: " + statistics.average());
    }
}
