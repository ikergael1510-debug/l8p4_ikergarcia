/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8p4_ikergarcia;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author CLT
 */
public class L8P4_IkerGarcia {
static Scanner leer = new Scanner (System.in);
static Random r = new Random();
static ArrayList<producto> productos = new ArrayList<producto>();
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int op= menu();
        while(op!=0){
            switch(op){
                case 1:{ejercicio1();
                    
                }
                    break;
                case 2: ejercicio2();
                    break;
                default:{
                    System.out.println("hoy me doy de baja");
                }
                
    }
    op= menu();
}
        
    }
    public static int menu(){
        System.out.println("menu");
        System.out.println("1.SucesionRam");
        System.out.println("2.cifrado");
        System.out.println("3.OcADec");
        System.out.println("4.salir");
        int op=leer.nextInt();
        return op;
    }
    public static void ejercicio1(){
        System.out.println("ingrese valor minimo : ");
        int mn = leer.nextInt();
        System.out.println("ingrese el valor maximo : ");
        int mx = leer.nextInt();
        while(mn<12||mx>20||mn>mn){
            System.out.println("ingrese un min de 12 y un max de 20 y el mn no puede ser menor que el max");
            System.out.println("ingrese valor minimo : ");
             mn = leer.nextInt();
            System.out.println("ingrese el valor maximo : ");
             mx = leer.nextInt();
        }
        ArrayList<Integer> listar= new ArrayList<>();
        listar=generarLista(listar,mn,mx);
        ImprimirLista(listar);
        System.out.println("el total de pares es "+contarPares(listar));
        System.out.println("el total de impares es "+ contarImpares(listar));
        ArrayList<Integer> lista= new ArrayList<>();
        lista=filtrarMayorAlPromedio(listar);
        ImprimirLista(lista);
        
        
    }
    public static ArrayList<Integer> generarLista(ArrayList<Integer> x,int mn , int mx){
        ArrayList<Integer> temp = new ArrayList<>();
        int tam=r.nextInt(mn, mx);
        for (int i = 0; i < tam; i++){
                temp.add(1+r.nextInt(mn, mx));
        }
        return temp;
    }
    public static void ImprimirLista ( ArrayList<Integer> X){
                for(int i=0;i<X.size();i++){
                System.out.print("["+X.get(i)+"]");
                }
                System.out.println("");
}
 public static int obtenermayor(ArrayList<Integer> X){
     int mayor = X.get(0);
     for(int i=0;i<X.size();i++){
            if(X.get(i)>mayor){
            mayor=X.get(i);
     
 }
            
}
     return mayor;
 }
 public static int obtenermenor(ArrayList<Integer> X){
     int menor = X.get(0);
     for(int i=0;i<X.size();i++){
            if(X.get(i)<menor){
            menor=X.get(i);
     
 }
            
}
     return menor;
 }
 public static int contarPares(ArrayList<Integer> X){
     int cont = 0;
     for (int i = 0; i < X.size(); i++) {
         if(X.get(i)%2==0){
             cont++;
         }
     }
     return cont;
 }
 public static int contarImpares(ArrayList<Integer> X){
     int cont = 0;
     for (int i = 0; i < X.size(); i++) {
         if(X.get(i)%2!=0){
             cont++;
         }
     }
     return cont;
 }
 public static ArrayList<Integer> filtrarMayorAlPromedio(ArrayList<Integer> X){ 
     int mayor= 0;
     ArrayList<Integer> temp = new ArrayList<>();
     int promedio =0;
     for (int i = 0; i < X.size(); i++) {
         promedio+=X.get(i);
         mayor++;
         
             }
     promedio=promedio/mayor;
     for (int i = 0; i < X.size(); i++) {
         if(X.get(i)>=promedio){
             temp.add(X.get(i));
         }
     }
     return temp;
            }
 public static void ejercicio2(){
     
     int opciones = 0 ;
     while (opciones!=7){
         System.out.println("1.registrar producto");
         System.out.println("2. mostrar inventario");
         System.out.println("3. buscar por codigo");
         System.out.println("4. buscar por nombre");
         System.out.println("5. valor total del inventario");
         System.out.println("6. producto mas caro");
         opciones= leer.nextInt();
         switch (opciones){
             case 1:{
              System.out.println("codigo: ");
              int codigo= leer.nextInt();
              System.out.println( "Nombre : ");
              String nombre = leer.next();
              System.out.println("precio");
              double precio = leer.nextDouble();
              
              System.out.println("stock ");
              int stock = leer.nextInt();
              
              System.out.println("producto registrado");
              
              producto temp = new producto(codigo, nombre, precio, stock);
              productos.add(temp);
              
             }
             case 2:{
                 System.out.println("");
             }
             
          }
         opciones = leer.nextInt();
     }
     }
 }
