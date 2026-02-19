
/*HAppy number*/

import java.util.*;

public class prg7{
    public static void main(String args[]) {
        Scanner in= new Scanner(System.in);
        int n= in.nextInt();
        while(n!=1 && n!=4){
            int count=0;
            while(n>0){
                int d=n%10;
                int count+=d*d;
                n=n/10;
                }
                n=count;
        }
    if(count==1)
    {
        System.out.println("Happy number");
    }
    else{
        System.out.println("Not A HAppy Number");
        }
    }
}
