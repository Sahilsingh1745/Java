public class righthollowtrangle {
    public static void main(String[] args) {
         for(int var1 = 0; var1 < 5; ++var1) {
         for(int var2 = 0; var2 <= var1; ++var2) {
            if (var2 != 0 && var2 != var1 && var1 != 4 && var1 != var2) {
               System.out.print(" ");
            } else {
               System.out.print("*");
            }
         }

         System.out.println();
      }
    }
}