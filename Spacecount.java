public class Spacecount {
    public static void main(String[] args) {
        String str=" this is rdc colllege";
        int Spacecount =0;
        for(int i=0; i< str.length(); i++){
            if(str.charAt(i)== ' ' &&str.charAt(i+1) !=' '){
                Spacecount++;

            }
        }
        Spacecount++;
        System.out.println(Spacecount);
    }
}
