import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter the number of cities: ");
        int num = input.nextInt();
        System.out.println("Your cities number: " + num);

        String name = input.next();
        System.out.println("Your name is: " + name);

        boolean isfalse = input.nextBoolean();
        System.out.println("Your true or false: " + isfalse);

        double salary = input.nextDouble();
        System.out.println("Your salary is: " + salary);
    }
}