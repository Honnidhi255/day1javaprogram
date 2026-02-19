import java.util.*;
class prg4{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int n=sc.nextInt();
            int count=0;
            int temp=n;
            int original=n;
            
            // Count the number of digits
            while(n>0){
                count++;
                n=n/10;
            }
            
            // Calculate sum of digits raised to the power of count
            n=temp;
            int sum=0;
            while(n>0){
                int digit=n%10;
                sum+=Math.pow(digit,count);
                n=n/10;
            }
            
            // Check if it's an Armstrong number
            if(sum==original){
                System.out.println(original + " is an Armstrong number");
            }
            else{
                System.out.println(original + " is not an Armstrong number");
            }
        }
    }
}
