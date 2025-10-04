package com.mycompany.vehiculo;
public class Vehiculo {
private  String marca;
public Vehiculo(String marca){
    this.marca=marca;
}
public String getMarca(){
    return marca;
}
  public String Mover(){
      System.out.println("Me estoy moviendo y mi marca es "+getMarca());
    return null;
  }    
}
