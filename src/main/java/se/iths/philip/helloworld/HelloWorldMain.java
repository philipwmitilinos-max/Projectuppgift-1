package se.iths.philip.helloworld;

public class HelloWorldMain {
    public static void main(String[] args) {
        String[] helloWorld = {"Hello", "World", "!"};
        printHelloWorld(helloWorld);
    }

    public static void printHelloWorld(String[] strings) {
        for (String str : strings) {
            System.out.println(str);
        }
    }
}
