public class Main {
    public static void main(String[] args) {
        Ogrenci.numara = 1231231232;
        System.out.println("Ogrenci numara: " + Ogrenci.numara);
        //staticte newlemeye gerek yok.
        Math.round(3.45); // burda da math sınıfını newlemedik çünkü staticle yazılmış
    }
}