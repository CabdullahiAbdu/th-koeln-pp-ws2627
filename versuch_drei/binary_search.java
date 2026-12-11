package versuch_drei;

import java.util.Arrays;
import java.util.Scanner;

public class binary_search {

    public binary_search() {

    }

    public int bsearch(String[] lookup, String keyWord) {
        int li = 0;
        int re = lookup.length - 1;
        while (li <= re) {
            int mi = (li + re) / 2;
            if (lookup[mi].compareToIgnoreCase(keyWord) == 0) {
                return mi;
            } else if (lookup[mi].compareToIgnoreCase(keyWord) < 0) {
                li = mi + 1;
            } else {
                re = mi - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            int arrayLength = readValidInteger(scanner, "How many Words do you want to Scan? (Min Amount: 6)", 6);
            String[] lookup = new String[arrayLength];
            for (int i = 0; i < arrayLength; i++) {
                lookup[i] = readValidString(scanner, "Please type one Word");
            }
            Arrays.sort(lookup, String.CASE_INSENSITIVE_ORDER);
            binary_search bs = new binary_search();

            while (true) {
                String keyword = readValidString(scanner, "Which Word do you want to find?");
                int li = 0;
                int re = lookup.length - 1;
                int pos = -1;
                while (li <= re) {
                    int mi = (li + re) / 2;
                    if (lookup[mi].compareToIgnoreCase(keyword) == 0) {
                        pos =  mi;
                        break;
                    } else if (lookup[mi].compareToIgnoreCase(keyword) < 0) {
                        li = mi + 1;
                    } else {
                        re = mi - 1;
                    }
                }
                if (pos != -1) {
                    System.out.println("The Word is found at Index:" + pos);
                } else {
                    System.out.println("Word cannot be found!");
                }
                boolean retry = askToContinue(scanner);
                if (!retry) {
                    return;
                }
            }
        }
    }

    private static String readValidString(Scanner scanner, String outputPrompt) {
        while (true) {
            System.out.println(outputPrompt);
            String word = scanner.nextLine();

            if (word.matches("^[a-zA-ZäöüÄÖÜß]+$")) {
                return word;
            }

            System.out.println("Error: Enter exactly valid Words.");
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