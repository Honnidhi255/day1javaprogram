

public class prg9{
    public static void main(String args[]) {
    int a=0,b=1,c=1;
        for (int i=0;i<10;i++){
            System.out.println(a);
            int z=a+b+c;
            a=b;
            b=c;
            c=z;
        }
    }
}
       