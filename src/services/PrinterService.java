package services;

import interfaces.Printer;

public class PrinterService {

    public void printMessage(Printer printer) {
        printer.print("Hello world!");
    }

    public void doSomething(String message) {
        System.out.println(message);
    }

}
