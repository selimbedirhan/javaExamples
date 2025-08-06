public class Main {
    public static void main(String[] args) {
        Kullanici kullanici = new Kullanici();
        GirisSonuc sonuc = kullanici.kontrolEt("selim", "simban");
        if (sonuc == GirisSonuc.BASARILI){
            System.out.println("Basarili");
        }else {
            System.out.println("Basarisiz");
        }
    }
}
