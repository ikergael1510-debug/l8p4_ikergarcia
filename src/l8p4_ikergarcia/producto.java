package l8p4_ikergarcia;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CLT
 */
public class producto {
private int codigo;
private String nombre;
private double precio;
private int stock;
    public producto(){
        
    }
public producto(int codigo, String nombre, double precio , int stock){
this.codigo = codigo;
this.nombre = nombre;
this.precio = precio;
this.stock = stock;
}
public int getcodigo (){
    return codigo;
}
public String getnombre(){
    return nombre;
}

}
