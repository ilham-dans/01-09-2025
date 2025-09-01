public class accounttest2 {
      public static void main(String[] args) {
        Bond bond1 = new Bond();
        bond1.name = "Ilham";
        bond1.balance = 5000;       
        bond1.setTermAndRate(24);   

        
        for (int i = 0; i < 3; i++) {
            System.out.println("\nBulan ke-" + (i + 1));
            bond1.earnInterest();
        }
    }
}
