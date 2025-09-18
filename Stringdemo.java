public class Stringdemo {
    public static void main(String[] args) {
        String name="Sahil";
        //String name2="Sahil";
        String name1= new String("Sahil");
        //String name1= new String("Sahil").intern();
        System.out.println(name ==name1);
        System.out.println((name.equals(name1)));

    }

}
