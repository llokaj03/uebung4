package h2;

public class H2_main {
    public static void main(String[] args){

        boolean x = true;
        boolean y = true;
        boolean a = true;
        boolean b = false;
        boolean c = true;

        int input = 5;

        if(input == 10 || input == 11){
            x = true;
        }else {
            x = false;
        }
        if(input == 11 || input == 1){
            y = true;
        }else {
            y = false;
        }
        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = !(x == y);

        if(E1 && E2){
            a = true;
        }else{
            a = false;
        }
        if(E1 || E3){
            b = true;
        }else{
            b = false;
        }
        if(!y){
            c = true;
        }else{
            c = false;
        }
        System.out.println("x hat den Wert: " + x);
        System.out.println("y hat den Wert: " + y);
        System.out.println("a hat den Wert: " + a);
        System.out.println("b hat den Wert: " + b);
        System.out.println("c hat den Wert: " + c);
    }
}
