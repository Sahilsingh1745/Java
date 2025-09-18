import java.util.*;
public class Solidsquarepattern {
    public static void printcol(int starCount){
        if (starCount <= 0) {
            return;
        }
        System.out.print("* ");
        printcol(starCount - 1);
    }
     public static void printrow(int rowCount,int colCount){
        if (rowCount <= 0) {
            return;
        }
        printcol(colCount);
        System.out.println();
        printrow(rowCount - 1, colCount);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int m = sc.nextInt();
        printrow(n, m);
    }
}
