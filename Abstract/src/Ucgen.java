public class Ucgen extends GeometrikSekil {

    private double taban;
    private double yukseklik;

    public double getTaban() {
        return taban;
    }

    public void setTaban(double taban) {
        this.taban = taban;
    }

    public double getYukseklik() {
        return yukseklik;
    }

    public void setYukseklik(double yukseklik) {
        this.yukseklik = yukseklik;
    }

    public Ucgen() {
    }

    public Ucgen(double taban, double yukseklik) {
        this.taban = taban;
        this.yukseklik = yukseklik;
        name = new String("ucgen");
    }


    @Override
    public void alanHesapla() {
        System.out.println("Alan: " + (getTaban() * getYukseklik())/2);
    }
}
