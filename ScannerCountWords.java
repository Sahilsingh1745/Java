import java.util.Scanner;
public class ScannerCountWords {

    public static void main(String[] args) {
        Scanner sc=new Scanner("rdec college");
        int wordcount=0;
        while(sc.hasNext()){
            wordcount++;
            sc.next();
        }
        System.out.println(wordcount);
    }
}
