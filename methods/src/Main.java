public class Main {
    public static void main(String[] args) {
        Cars myCar = new Cars("volvo", "grey", 2020, 330);
        Cars myCar2 = new Cars("mercedes");
        Cars myCar3 = new Cars();
        myCar2.speed = 300;
        myCar3.speed = 320;
        myCar2.year = 2020;
        myCar3.year = 2021;
        myCar3.name = "reno";
        myCar2.color = "black";
        myCar3.color = "blue";

        System.out.println(myCar.name + " " + myCar.color + " " + myCar.year + " " + myCar.speed);
        System.out.println(myCar2.name + " " + myCar2.color + " " + myCar2.speed +  " " + myCar2.year );
        System.out.println(myCar3.name + " " + myCar3.color + " " + myCar3.speed +  " " + myCar3.year);
    }
}