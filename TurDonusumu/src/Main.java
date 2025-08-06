public class Main {
    public static void main(String[] args) {
        String number = "5";
        int numberInt = Integer.parseInt(number); //ikisi de String to Int
        int numberInt2 = Integer.valueOf(number);
        System.out.println("String to integer: " + numberInt);
        System.out.println("Integer to integer: " + numberInt2);

        int num = 8;
        String numStr = String.valueOf(num);
        System.out.println("Integer to String: " + numStr);

        double num3 = 32.55;
        int num2 = (int) num3;
        System.out.println("Double to int: " + num2);

        byte num5 = 55;
        String num5Str = String.valueOf(num5);
        System.out.println("Byte to string: " + num5Str);
    }
}