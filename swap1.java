public class swap1 {
    public static void main(String[] args) {
        int num = 12345;
        int temp = num;
        int len = 0;
        int firstDigit = 0, lastDigit = 0, pow = 1;
        lastDigit = num % 10;
        while (temp > 0) {
            len++;
            firstDigit = temp % 10;
            temp = temp / 10;
            if (temp > 0) pow *= 10;
        }
    
        int middle = (num % pow) / 10;
        
        int swapped = lastDigit * pow + middle * 10 + firstDigit;
        System.out.println(swapped);
    }
    
}
