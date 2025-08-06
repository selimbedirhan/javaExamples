import java.util.Random;

public class GiseNumarasi {
    private String tckn;

    public void setTckn(String tckn) {
        if(tckn.length() == 11 && tckn.matches("[0-9]*")) {
            this.tckn = tckn;
        }
    }
    public String getTckn() {
        return tckn;
    }

    public void giseNoVer(){
        Random rand = new Random();
        int randomNum = rand.nextInt(100);
        if(tckn!=null){
            System.out.println("Gise Numarasi "+randomNum);
        }else{
            System.out.println("Lütfen gecerli bir tckn giriniz!");
        }
    }
}

