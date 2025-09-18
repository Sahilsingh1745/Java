import java.util.Scanner;
public class Factorialno {
    public static void main(String[] args) {
        int n,fact=1;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your no :");
        n=sc.nextInt();
        for (int a=1;a<=n;a++){
            fact=fact*a;
        }
        System.out.println("Factorial no:"+fact);
    }
}
