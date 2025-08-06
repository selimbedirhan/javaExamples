import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Adi giriniz: ");
        String name = scanner.nextLine();
        System.out.println("Ders adini giriniz: ");
        String lesson = scanner.nextLine();
        System.out.println("Vize 1 giriniz: ");
        int vize1 = scanner.nextInt();
        System.out.println("Vize 2 giriniz: ");
        int vize2 = scanner.nextInt();
        System.out.println("Final notunu giriniz");
        int finalNot = scanner.nextInt();
        double result = vize1* 0.3 + vize2*0.3 + finalNot * 0.4;
        if(result > 60) {
            System.out.println(name +" "+ lesson +" dersinden "+ result +" notu ile gecmistir");
        }else{
            System.out.println(name +" "+ lesson +" dersinden "+ result +" notu ile derstten kalmistir");
        }
    }
}