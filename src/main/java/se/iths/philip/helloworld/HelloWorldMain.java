package se.iths.philip.helloworld;

public class HelloWorldMain {
    public static void main(String[] args) {

        printHelloWorld();
    }

    static String[] printHelloWorld() {
        String[] message = {"Hello", "World", "!"};
        for (String s : message) {
            System.out.println(s);
        }
        return message;
    }
}
