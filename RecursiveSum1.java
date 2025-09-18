public class RecursiveSum1 {
   

    public static int sum1(int s){
        if(s==0){
            return 0;
        }
        return s%10 + sum1(s/10);
    }
    public static void main(String[] args) {
        int s = 123456;
        int result1 = sum1(s);
        System.out.println("Sum of digits of " + s + " is " + result1);
    }

 }

