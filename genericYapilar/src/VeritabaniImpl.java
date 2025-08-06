public class VeritabaniImpl implements IVeritabani <Ogrenci>{

    @Override
    public void ekle(Ogrenci clazz) {
        System.out.println("ogrenci eklendi");
    }

    @Override
    public void sil(Ogrenci clazz) {
        System.out.println("ogrenci silindi");
    }

    @Override
    public void guncelle(Ogrenci clazz) {
        System.out.println("ogrenci guncellendi");
    }
}
