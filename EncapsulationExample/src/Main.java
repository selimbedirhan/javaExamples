import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GiseNumarasi giseNumarasi = new GiseNumarasi();

        System.out.println("tckn giriniz: ");
        String tckn =sc.nextLine();
        giseNumarasi.setTckn(tckn);
        giseNumarasi.giseNoVer();

        sc.close();
    }
}