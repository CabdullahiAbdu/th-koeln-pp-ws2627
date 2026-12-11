package versuch_drei;

import java.util.Scanner;

public class Calculate_hashstring {
    private final int m;

    public Calculate_hashstring(int m) {
        this.m = m;
    }

    public int createHashValue(String input ) {
        int charValue = 0;
        for(int i = 0; i < input.length(); i++)
        {
            charValue += input.charAt(i);
        }
        int hash = charValue % this.m;
        return hash;
    }

    public static void main(String[] args) {
    
        try (Scanner scanner = new Scanner(System.in)) {
            while(true)
            {
            String inputWord = readValidString(scanner, "Type in your Word");
            final int modulo = readValidInteger(scanner, "Type in your Modulo Integer", 1);

            Calculate_hashstring ch = new Calculate_hashstring( modulo);
            int hashValue = ch.createHashValue(inputWord);
            System.out.println("Calculated Hashvalue is:" + hashValue);
            boolean retry = askToContinue(scanner);
            if(!retry){return;}
            }
        }
    }

    // Sub Methods
    private static String readValidString(Scanner scanner, String outputPrompt) {
        while (true) {
            System.out.println(outputPrompt);
            String word = scanner.nextLine();

            if (word.matches("^[\\x20-\\x7E]+$")) {
                return word;
            }

            System.out.println("Error: Enter exactly valid ASCI-Inputs.");
        }
    }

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

    private static boolean askToContinue(Scanner scanner) {
    while (true) {
        System.out.println("Do you want to enter another string? (y/n)");
        String input = scanner.nextLine().trim();

        if (input.equalsIgnoreCase("y")) {
            return true;
        }
        if (input.equalsIgnoreCase("n")) {
            return false;
        }
        System.out.println("Error: Please enter only 'y' for yes or 'n' for no.");
    }
}

}