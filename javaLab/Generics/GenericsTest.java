package javaLab.Generics;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javaLab.Generics.Demo.BoxDemo;
import javaLab.Generics.Demo.ConverterDemo;
import javaLab.Generics.Demo.ExtendsDemo;
import javaLab.Generics.Demo.GenericsInterfaceDemo;
public class GenericsTest {
    public static void main(String[] args) {
        GenericsInterfaceDemo genericsInterfaceDemo = new GenericsInterfaceDemo();
        BoxDemo boxDemo = new BoxDemo();
        ConverterDemo converterDemo = new ConverterDemo();
        ExtendsDemo extendsDemo = new ExtendsDemo();
        BufferedReader line = new BufferedReader(new InputStreamReader(System.in));
        try {

            boxDemo.execute();
            line.readLine();

            converterDemo.execute();
            line.readLine();

            extendsDemo.execute();
            line.readLine();

            genericsInterfaceDemo.execute();
            line.readLine();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}