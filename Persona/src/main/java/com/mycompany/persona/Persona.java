package com.mycompany.persona;
public class Persona {
private String nombre;
public  Persona(String nombre){
    this.nombre=nombre;
}
public String getNombre(){
    return nombre;
}
public void Presentarse(){
    System.out.println("Hola soy una persona y mi nombre es "+getNombre());
}
}
