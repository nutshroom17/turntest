package javaLab.Generics.Demo;

import java.util.function.Function;

public class ConverterDemo {
    // Function<T, R>用法?
    // 
    public void execute() {
        Integer num1 = convert("114514", Integer::parseInt);
        String str1 = convert(1919, String::valueOf);
        Ramen ramen = convert(810, Ramen::eatRamen);
        //Ramen ramen = convert(810, Ramen::new);
        System.out.println("======================");
        System.out.println("[demo2]");
        System.out.println(num1 + " type: " + num1.getClass());
        System.out.println(str1 + " type: " + str1.getClass());
        System.out.println(ramen.getPrice() + " yen for one cup. " + ramen.comment());
        System.out.println("======================");
        
    }
    public static <T, R> R convert(T source, Function<T, R> converter) {
        return converter.apply(source);
    }
}


class Ramen {
    private int price;
    public Ramen(int price) {
        this.price = price;
    }
    public static Ramen eatRamen(int price) {
        return new Ramen(price);
    }
    public int getPrice() {
        return price;
    }
    public String comment() {
        return "Oishi!";
    }
}