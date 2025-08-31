public class Update_ArmStrong {
    public static void main(String[] args) {
        int num = 153;
        int temp = num;
        int count = 0;
        while (temp != 0) {
            count++;
            temp /= 10;}
        int sum = 0;
        temp = num;
        while (temp != 0) {
            int last = temp % 10;
            temp /= 10;
            sum+=Math.pow(last,count);}
        if (sum == num) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}