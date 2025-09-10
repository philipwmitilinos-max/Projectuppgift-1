package se.iths.philip.helloworld;

public class HelloWorldMain {
    public static void main(String[] args) {

        helloWorld();
    }

    static String[] helloWorld() {
        String[] message = new String[]{"Hello", "World", "!"};
        for (int i = 0; i < message.length; i++) {
            System.out.println(message[i]);
        }
        return message;
    }
}
