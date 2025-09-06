package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Doctor myDoctor = new Doctor();
        myDoctor.name = "Alejandro López";
        myDoctor.showName();

        Doctor myDoctor2 = new Doctor("Milton Munoz");
        myDoctor2.name = "Esteban Mendez";
        myDoctor2.showName();

    }
}