public class PraUTS2 {
    public static void main(String[] args) {
        int rows = 3;
        int cols = 8;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if ((i + j) %2 == 0) {
                    System.out.print("A ");
                } else {
                    System.out.print("B ");
                } 
            } 
            System.out.println(); 
        }
    }
}
