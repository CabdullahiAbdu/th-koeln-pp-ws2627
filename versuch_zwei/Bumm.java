public class Bumm {
    public static void printSingleLoop() {
        for (int i = 0; i <= 99; i++) {
            if (i % 7 == 0 || i % 10 == 7 || i / 10 == 7) {
                System.out.print("bumm ");
            } else {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
    public static void printNestedLoop() {
        for (int tens = 0; tens <= 9; tens++) {
            for (int ones = 0; ones <= 9; ones++) {
                int number = tens * 10 + ones;
                if (number % 7 == 0 || tens == 7 || ones == 7) {
                    System.out.print("bumm ");
                } else {
                    System.out.print(number + " ");
                }
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        printSingleLoop();
        System.out.println();
        printNestedLoop();
    }
}