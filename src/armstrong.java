public class armstrong {
    public static void main(String[] args) {
        int num = 153;
        int temp = num;
        int count = 0;
        while (temp != 0) {
            count++;
            temp /= 10;
        }
        int sum = 0;
        temp = num;
        while (temp != 0) {
            int last = temp % 10;
            int pow = 1;
            for (int i = 1; i <= count; i++) {
                pow = pow * last;
            }
            sum += pow;
            temp /= 10;

        }
        if (sum == num) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }

    }}