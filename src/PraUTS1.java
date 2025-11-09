public class PraUTS1 {
    public static void main(String[] args) {
        int a = 6;
        int b = -4;
            System.out.print("\n" + a + " ");
        
            for ( int c = 5; c <=11; c+=2) {
                a +=b;
                System.out.print(a + " ");
                a +=c;
                System.out.print(a + " ");
                b -=2;
            }


    }
   

}