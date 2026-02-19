import java.util.*;

public class prg6 {
    public static void main(String args[]) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int count = 0;

        while (n > 0) {
            if ((n & 1) == 1) {  // check last bit
                count++;
            }
            n = n >> 1;  // right shift
        }

        System.out.println("Hamming count = " + count);
    }
}
