import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            FileWriter file  = new FileWriter("deneme.txt");
            file.write("Deneme is a deneme.");
            file.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            BufferedReader reader = new BufferedReader(new FileReader("deneme.txt"));
            String line = reader.readLine();
            System.out.println(line);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        File file2 = new File("deneme2.txt");
        try {
            if (!file2.exists()) {
                file2.createNewFile();
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }

        try {
            FileWriter fileWriter = new FileWriter("deneme2.txt");
            fileWriter.write("seni seviyem mi ");
            fileWriter.close();
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        try {
            FileReader fileReader = new FileReader("deneme2.txt");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            System.out.println(bufferedReader.readLine());

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        File file3 = new File("deneme3.txt");
        try {
            if (!file3.exists()) {
                file3.createNewFile();
            }else {
                Scanner scanner = new Scanner(new FileReader(file3));
                while (scanner.hasNextLine()) {
                    System.out.println(scanner.nextLine());

                }
            }
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
        bufferedWriter();
        bufferedReader();
    }
    public static void bufferedWriter() {
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(new File("deneme.txt"), true))) {
            bufferedWriter.write("\nDeneme3 is a deneme.\n");
            bufferedWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void bufferedReader() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("deneme.txt")));
            while(bufferedReader.ready()) {
                System.out.println(bufferedReader.readLine());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
