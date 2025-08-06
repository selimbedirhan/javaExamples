public class Ogrenci {
    private int id;
    private String adi;
    private String soyadi;
    private int okulNo;

    public Ogrenci(int id, String adi, String soyadi, int okulNo) {
        this.id = id;
        this.adi = adi;
        this.soyadi = soyadi;
        this.okulNo = okulNo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAdi() {
        return adi;
    }

    public void setAdi(String adi) {
        this.adi = adi;
    }

    public String getSoyadi() {
        return soyadi;
    }

    public void setSoyadi(String soyadi) {
        this.soyadi = soyadi;
    }

    public int getOkulNo() {
        return okulNo;
    }

    public void setOkulNo(int okulNo) {
        this.okulNo = okulNo;
    }
}
