package javaLab.FunctionInterface;

public class FunctionDemo {
    public static void main(String[] args) {
        MessageBox messageService = messege -> System.out.println("Hello " + messege);
        messageService.sayMessage("world");
    }

}