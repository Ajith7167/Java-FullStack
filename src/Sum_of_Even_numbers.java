public class Sum_of_Even_numbers {
    public static void main(String[] args) {
        // Array input
        int[] arr = {5, 6, 7, 8, 10, 13, 20};

        int sum = 0;

        // Loop through array
        for (int num : arr) {
            if (num % 2 == 0) {  // check even
                sum += num;
            }
        }

        System.out.println("Sum of even numbers in array = " + sum);
    }
}
