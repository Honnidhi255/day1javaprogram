/*Capricons number */
import java.util.*;
class prg5  {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Entre the number");

        int n=sc.nextInt();
        int numsq=n*n;
        int divisor = 10;
        while (divisor <= numsq) {
            if ((numsq % divisor) + (numsq / divisor) == n) {
                System.out.println("It's Kaprekar's number");
                return;
            }
            divisor *= 10;
        }
        System.out.println("Not a Kaprekar's number");

}
    
}

