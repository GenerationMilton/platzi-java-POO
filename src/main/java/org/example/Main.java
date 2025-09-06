package org.example;

import static org.example.ui.UIMenu.*;

public class Main {

    public static void main(String[] args) {

        Doctor myDoctor = new Doctor();
        myDoctor.name = "Alejandro López";
        myDoctor.showName();
        myDoctor.showId();
        System.out.println(Doctor.id);

        Doctor mYDoctorAnn = new Doctor();
        myDoctor.showId();
        System.out.println(Doctor.id);

       showMenu();
    }

}