package se.iths.philip.helloworld;


public class HelloWorldMain {
    public static void main(String[] args) {

        String[] helloWorld = {"Hello", "World", "!"};
        printHelloWorld(helloWorld);

        int[] number = {10, 20, 30, 40, 50, 60};
        printMaxArray(number);

        double a = 10.2;
        double b = 15.4;
        printMaxNumber(a, b);

        String firstName = "Philip";
        String lastName = "Mitilinos";
        printFullName(firstName, lastName);
    }

    public static void printHelloWorld(String[] strings) {
        for (String str : strings) {
            System.out.println(str);
        }
    }

    public static void printMaxArray(int[] number) {

        int max = number[0];
        for (int numbers : number) {
            max = Math.max(max, numbers);
        }
        System.out.println(max);
    }

    public static void printMaxNumber(double a, double b) {
        System.out.println(Math.max(a, b));
    }

    public static void printFullName(String firstName, String lastName) {
        System.out.println(firstName + " " + lastName);
    }
}
