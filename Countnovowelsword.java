import java.util.Scanner;
public class Countnovowelsword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Name:");
        String Name=sc.nextLine();
        int count =0;
        for(int i=0;i<Name.length();i++){
            int a =Name.charAt(i);
            if(a=='a'||a=='e'||a=='i'||a=='o'||a=='u'||a=='A'||a=='E'||a=='I'||a=='O'||a=='U'){
                count=count+1;
            }
        }
        System.out.println("totel no vowels:"+count);
    }
}
