public class Pattern1 {
    public static void main(String[] args) {
        char a = '*';

        for (int i = 0; i < 10; i++) {
            for (int j = 1; j <= i; j++) {
                System.err.print(" " + a);
            }
            System.out.println(" ");
        }

    }
}
