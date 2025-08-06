public class Calisan {
    private int id;
    private String adi;
    private String soyadi;
    private String email;

    public Calisan(int id, String adi, String soyadi, String email) {
        this.id = id;
        this.adi = adi;
        this.soyadi = soyadi;
        this.email = email;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
