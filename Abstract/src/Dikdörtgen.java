public class Dikdörtgen extends GeometrikSekil {
    private double en;
    private double boy;

    public double getEn() {
        return en;
    }

    public void setEn(double en) {
        this.en = en;
    }

    public double getBoy() {
        return boy;
    }

    public void setBoy(double boy) {
        this.boy = boy;
    }

    public Dikdörtgen(){
    }

    public Dikdörtgen(double en, double boy, String name){
        this.en = en;
        this.boy = boy;
        super.name = name;
    }

    @Override
    public void alanHesapla() {
        System.out.println("Alan: " + (getEn() * getBoy()));
    }
}
