import java.util.*;
class prg13{
    public static void main(String args[]){
        try (Scanner sc = new Scanner(System.in)) {
            char ch = sc.next().charAt(0);
            ch = Character.toUpperCase(ch);
        String color=switch(ch){
            case 'V'->{yield "Violet";}
            case 'I'->{yield "Indigo";}
            case 'B'->{yield "Blue";}
            case 'G'->{yield "Green";}
            default->{yield "Invalid INput";}
        };
        System.out.println("Color is"+color);
        }
    }
}