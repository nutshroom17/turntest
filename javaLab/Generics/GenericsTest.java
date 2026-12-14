package javaLab.Generics;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javaLab.Generics.Demo.BoxDemo;
import javaLab.Generics.Demo.ConverterDemo;
import javaLab.Generics.Demo.ExtendsDemo;
public class GenericsTest {
    public static void main(String[] args) {
        BoxDemo boxDemo = new BoxDemo();
        ConverterDemo converterDemo = new ConverterDemo();
        ExtendsDemo extendsDemo = new ExtendsDemo();
        BufferedReader line = new BufferedReader(new InputStreamReader(System.in));
        try {

            boxDemo.excute();
            line.readLine();

            converterDemo.excute();
            line.readLine();

            extendsDemo.excute();
            line.readLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}