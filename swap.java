public class swap {
        public static void main(String[] args) {
        int num = 12345;
        int d1 = num / 10000;         //1
        int d2 = (num / 1000) % 10;   //2
        int d3 = (num / 100) % 10;    //3
        int d4 = (num / 10) % 10;     //4
        int d5 = num % 10;            //5

        int swapped = d5 * 10000 + d2 * 1000 + d3 * 100 + d4 * 10 + d1;
        System.out.println(swapped); 


    }
}

    

