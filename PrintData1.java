public class PrintData1 {
    static void PrintData1(int count) {
        if (count <=0){
            return;
        }
        System.out.println(count);
        PrintData1(count - 1);
    }
    public static void main(String[] args) {
        PrintData1(5);
    }
}