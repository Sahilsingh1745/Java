public class RecursiveSum {
    public static int sum(int n) {
        if (n == 0) {
            return 0;
        }
        return n + sum(n - 1);
    }
    public static int sum1(int s) {
        if (s == 0) {
            return 0;
        }
        return s % 10 + sum1(s / 10);
    }
    public static void main(String[] args) {
        int n = 5;
        int s= 12345;
        int result = sum(n);
        int result1 = sum1(s);
        System.out.println("Sum "+ result);
        System.out.println("Sum of digits of " + s + " is " + result1);
    }
}
