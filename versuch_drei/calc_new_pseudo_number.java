package versuch_drei;

import java.util.Scanner;
public class calc_new_pseudo_number 
{

    public calc_new_pseudo_number()
    {

    }

    public int calculateRandomNummber(int a, int b, int z, int m) {
        // m + 2 runs so you can see when the sequence starts repeating
        int result = 0;
            int zf = Math.floorMod(((long) a * z) + b, m);
            z = zf;
            result = zf;
        return result;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            final int a = readValidInteger(scanner, "Please type in Integer a", Integer.MIN_VALUE);
            final int b = readValidInteger(scanner, "Please type in Integer b", Integer.MIN_VALUE);
            final int z = readValidInteger(scanner, "Please type in Integer z", Integer.MIN_VALUE);
            final int m = readValidInteger(scanner, "Please type in Modulo m", 1);

            calc_new_pseudo_number gn = new calc_new_pseudo_number();
            gn.calculateRandomNummber(a, b, z, m);
            
        }
    }
    // Sub Methods
    private static int readValidInteger(Scanner scanner, String outputPrompt, int minValue) {
        while (true) {
            System.out.println(outputPrompt);
            String input = scanner.nextLine();

            try {
                int validNumber = Integer.parseInt(input);
                if (validNumber >= minValue) {
                    return validNumber;
                }
                System.out.println("Error: Value is too small.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }
    }
}
