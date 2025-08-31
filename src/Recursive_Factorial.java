public class Recursive_Factorial {
    static int factorial(int n){
        if(n==0) {
            return 0;
        }else if( n==1){
            return 1;
        }
        return n*factorial(n-1);
    }
    public static void main(String[] args) {

        int res=factorial(5);
        System.out.println(res);

    }
}
