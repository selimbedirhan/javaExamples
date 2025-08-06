public class Main {
    public static void main(String[] args) {
        Veritabani<Ogrenci> veritabani = new Veritabani();
        Ogrenci ogrenci = new Ogrenci(12,"selim","plmk",3432432);
        veritabani.kaydet(ogrenci);
        System.out.println(ogrenci.getAdi());

        Veritabani<Calisan> veritabani1 = new Veritabani();
        Calisan calisan = new Calisan(32,"dfsdf","esda","fdsdsfdsf");
        veritabani1.sil(calisan);

        Veritabani<String> veritabani2 = new Veritabani();
        veritabani2.kaydet("fsdfsdfsd");
    }
}
