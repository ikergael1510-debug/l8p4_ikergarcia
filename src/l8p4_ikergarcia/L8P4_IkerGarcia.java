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
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int op= menu();
        while(op!=0){
            switch(op){
                case 1:{
                    
                }
                    break;
                case 2: 
                    break;
                default:{
                    System.out.println("hoy me doy de baja");
                }
    }
    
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
        ArrayList<Integer> listar= new ArrayList<>();
        
    }
    public static ArrayList<Integer> llenarlista(ArrayList<Integer> x,int mn , int mx){
        ArrayList<Integer> temp = new ArrayList<>();
        for (int i = 0; i < x.size(); i++){
                temp.add(1+r.nextInt());
        }
        return temp;
    }
}