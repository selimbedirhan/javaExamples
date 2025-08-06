public class Kullanici {
    private String kullaniciAdi = "selim";
    private String kullaniciSifre = "simban";

    public GirisSonuc kontrolEt(String kullaniciAdi, String kullaniciSifre) {
        if(kullaniciAdi.equals(this.kullaniciAdi) && kullaniciSifre.equals(this.kullaniciSifre)) {
            return GirisSonuc.BASARILI;
        }else{
            return GirisSonuc.BASARISIZ;
        }
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public void setKullaniciAdi(String kullaniciAdi) {
        this.kullaniciAdi = kullaniciAdi;
    }

    public String getKullaniciSifre() {
        return kullaniciSifre;
    }

    public void setKullaniciSifre(String kullaniciSifre) {
        this.kullaniciSifre = kullaniciSifre;
    }
}
