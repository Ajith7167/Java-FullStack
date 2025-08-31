public class Ignore_5_at_Last {
    public static void main(String[] args) {
                int num=7;
                for(int i=1;i<=10;i++){
                    int a=num*i;
                    if(a%10==5){
                        continue;
                        //System.out.println(a+i);
                    }
                    System.out.println(a);
                }
            }
        }


