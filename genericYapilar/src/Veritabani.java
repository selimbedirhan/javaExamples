public class Veritabani <T>{
    public void kaydet(T obje){
        System.out.println("Kaydedildi");
    }

    public void sil(T obje){
        System.out.println("Sil");
    }

    public T guncelle(T obje){
        return obje;
    }
}
