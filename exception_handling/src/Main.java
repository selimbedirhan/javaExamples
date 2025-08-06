public class Main {
    public static void main(String[] args) {
        try{
            int[] array = {1,2,3,4,5};
            System.out.println(array[30]);
            String a = null;
            a.toString();
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }catch (NullPointerException e){
            System.out.println(e.getMessage());
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("her zaman calisan bloklardır. hata olsun olmasın fark etmez.");
            //genellikler veritabani kapatma islemlerinde kullanılır gündelik hayatta
        }
        System.out.println("selam");
    }
}
