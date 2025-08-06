import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Numara giriniz: ");
        int number = input.nextInt();
        boolean asalSayiMi = true;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                asalSayiMi = false;
                break;
            }
        }
        if (asalSayiMi) {
            System.out.println(number + " asal sayidir.");
        }else{
            System.out.println(number + " asal sayi degildir.");
        }
    }
}