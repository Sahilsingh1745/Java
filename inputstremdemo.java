import java.io.*;

public class inputstremdemo {
    public static void main(String[] args) throws Exception
    {
        InputStream in= new FileInputStream("input1.txt");
        int data;
        while(( data= in.read())!=-1)
        {
            System.out.print((char)data);
        }
        in.close();
    }
    
}
