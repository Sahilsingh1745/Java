public class RecursiveCount {
    static void reverseCount(int count ,int n){
        if (count > n){
            return;
        }
        System.out.println(count);
        reverseCount(count + 1, n);
    }
    public static void main(String[] args) {
        reverseCount(1, 5);
    }
}