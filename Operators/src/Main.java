public class Main {
    public static void main(String[] args) {
        int sayi1 = 5;
        sayi1++;
        sayi1++;
        sayi1--;
        System.out.println(sayi1);

        int sayi2 = 6;
        String sonuc = sayi2>sayi1 ?  "Sayi2 buyuktur.": "Sayi1 buyuktur."; // ?: uclu operator
        System.out.println("sonuc: " + sayi2);

    }
}