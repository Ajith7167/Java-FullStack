public class Reverse_rangenums {
      static void printnum(int num) {
        if(num==0){
            return;
        }
        printnum(num-1);
         System.out.println(num);

    }

    public static void main(String[] args) {
        printnum(10);
    }
}
