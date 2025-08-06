import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] nameArrays = {"selim","bedirhan","batuhan","berk","emirhan","kemal"};
        for(String name : nameArrays){
            System.out.println(name);
        }

        int[] notes = new int[4];
        Scanner input = new Scanner(System.in);
        for(int i = 0; i < notes.length; i++){
            System.out.println(i+1 + ". elemani giriniz: ");
            notes[i] = input.nextInt();
        }
        for(int note : notes){
            System.out.println(note);
        }
    }
}