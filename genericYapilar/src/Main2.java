public class Main2 {
    public static void main(String[] args) {
        Integer[] intDizi = {2,3,4,5};
        Double[] doubleDizi = {1.2,3.3,4.4,5.5};
        String[] stringDizi = {"s","o","n","g","f"};

        yazdir(intDizi);
        System.out.println("-------------------");
        yazdir(doubleDizi);
        System.out.println("-------------------");
        yazdir(stringDizi);

    }

    public static <T> void yazdir(T[] dizi){
        for (T obj : dizi){
            System.out.println(obj);
        }
    }
}
