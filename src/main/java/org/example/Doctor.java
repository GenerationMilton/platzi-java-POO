package org.example;

public class Doctor {
    //atributos
    int id;
    String name;
    String speciality;

    //metodo constructor
    Doctor(){
        System.out.println("Construyendo el objeto doctor");
    }
    Doctor(String name){
        System.out.println("El nombre del Doctor asignado es: " + name);
    }
    //Comportamientos
    public void showName(){
        System.out.println(name);
    }
}
