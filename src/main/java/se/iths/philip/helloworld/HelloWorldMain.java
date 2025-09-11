package se.iths.philip.helloworld;

public class HelloWorldMain {
    public static void main(String[] args) {
        String[] helloWorld = {"Hello", "World", "!"};
        printHelloWorld(helloWorld);
        printMaxArray();
    }

    public static void printHelloWorld(String[] strings) {
        for (String str : strings) {
            System.out.println(str);
        }
    }

    public static void printMaxArray() {
        int[] number = {10, 20, 30, 40, 50, 60};
        int max = number[0];
        for (int numbers : number) {
            max = Math.max(max, numbers);
        }
        System.out.println(max);
    }
}
