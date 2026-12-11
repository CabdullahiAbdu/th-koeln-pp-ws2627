package versuch_drei;

import java.util.Scanner;
public class pseudo_numbers_chain 
{

    public pseudo_numbers_chain()
    {

    }

    public int calculateRandomNummber(int a, int b, int z, int m, int count) {
        int result = 0;
        if(count < 20)
        {
            int zf = (int) Math.floorMod(((long) a * z) + b, m);
            result = zf;
            count++;
            System.out.println((int)result);
            calculateRandomNummber(a, b, zf, m, count);
        }
        return result;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            final int a = readValidInteger(scanner, "Please type in Integer a", Integer.MIN_VALUE);
            final int b = readValidInteger(scanner, "Please type in Integer b", Integer.MIN_VALUE);
            final int m = readValidInteger(scanner, "Please type in Modulo m", 1);

            pseudo_numbers_chain gn = new pseudo_numbers_chain();
            gn.calculateRandomNummber(a, b, 0, m,0 );
            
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
