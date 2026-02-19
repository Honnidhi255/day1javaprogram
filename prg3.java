/*Sum of digits and product of digits equal to the number is called special number */
class prg3 {
    public static void main(String[] args) {
        int a=18;
        int sum=a%10+a/10;
        int product=a%10*a/10;
        if(sum+product==a){
            System.out.println("Special number");
        }
        else{
            System.out.println("not special number");
        }

        
    }
    
}
