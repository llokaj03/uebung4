package h3;

public class H3_main {
    public static void main(String[] args){
        float celsiusFloat = 14.2f;
        float fahrenheitFloat = 20;
        double celsiusDouble = 10.2;
        double fahrenheitDouble = 40;

        fahrenheitFloat = celsiusFloat * 9/5 + 32;
        fahrenheitDouble = celsiusDouble * 9/5 + 32;

        System.out.println(fahrenheitFloat);
        System.out.println(fahrenheitDouble);
    }
}
