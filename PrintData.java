public class PrintData {
    static void PrintData(int count) {
        if (count == 20){
            return;
        }
        System.out.println("Java");
        PrintData(count + 1);
    }
    public static void main(String[] args) {
        PrintData(1);
    }
}