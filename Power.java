public class Power {
    public static void main(String[] args) {
        int base = 2;
        int exponent = 3;
        int power = 1;

        for (int i = 0; i < exponent; i++) {
            power *= base;
        }

        System.out.println(base + " raised to the power of " + exponent + " is: " + power);
        
    
    }
}
