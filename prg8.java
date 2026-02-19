import java.util.*;

public class prg8{
    public static void main(String args[]) {
        
        int a=0,b=1;
        int c=0;
        

        for(int i=0;i<10;i++)
        {
            System.out.println(a);
            c=a+b;
            a=b;
            b=c;
    
        }
        System.out.println(c);
        }
    }


