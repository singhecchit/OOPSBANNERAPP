public class OOPSBannerUC5 {

    public static void main(String[] args) {
        printOOPSBanner();
    }

    private static void printOOPSBanner() {

        int rows = 5;
        int cols = 5;

        for (int i = 0; i < rows; i++) {

            printO(i, cols);
            System.out.print(" ");

            printO(i, cols);
            System.out.print(" ");

            printP(i, cols);
            System.out.print(" ");

            printS(i, cols);

            System.out.println();
        }
    }

    private static void printO(int row, int size) {
        if (row == 0 || row == size - 1)
            System.out.print("*****");
        else
            System.out.print("*   *");
    }

    private static void printP(int row, int size) {
        if (row == 0 || row == size / 2)
            System.out.print("*****");
        else if (row < size / 2)
            System.out.print("*   *");
        else
            System.out.print("*");
    }

    private static void printS(int row, int size) {
        if (row == 0 || row == size / 2 || row == size - 1)
            System.out.print("*****");
        else if (row < size / 2)
            System.out.print("*");
        else
            System.out.print("    *");
    }
}