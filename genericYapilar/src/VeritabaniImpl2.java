public class VeritabaniImpl2 implements IVeritabani<Calisan>{
    @Override
    public void ekle(Calisan clazz) {
        System.out.println("calisan eklendi");
    }

    @Override
    public void sil(Calisan clazz) {
        System.out.println("calisan silindi");
    }

    @Override
    public void guncelle(Calisan clazz) {
        System.out.println("calisan guncellendi");
    }
}
