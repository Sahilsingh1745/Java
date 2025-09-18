public class ReverseCount {
    static void reverseCount(int count ){
        if (count <= 0){
            return;
        }
        System.out.println(count);
        reverseCount(count - 1);
    }
    public static void main(String[] args) {
        reverseCount(5);
    }
}
