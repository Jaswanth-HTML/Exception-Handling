import java.util.Scanner;

public class ExecptHand {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter the first number (x): ");
            int x = Integer.parseInt(sc.nextLine());

            System.out.print("Enter the second number (y): ");
            int y = Integer.parseInt(sc.nextLine());

            int z = x / y;
            System.out.println("Result of x / y = " + z);

            int[] numbers = {10, 20};
            
            System.out.println("Accessing 3rd element: " + numbers[2]);

        } catch (ArithmeticException | NumberFormatException e) {
            System.out.println("Caught an Input or Arithmetic Exception: " + e);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an Array Error: " + e);
        } finally {
            sc.close();
            System.out.println("Program execution finished.");
        }
    }
}