public class Pattern {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j % 2!=0 ? "1" : "0");
                System.out.println();
            }
            for (i = 5; i >=1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j % 2 == 0 ? "1" : "0");

                System.out.println();
            }
                }
            }
        }
    }