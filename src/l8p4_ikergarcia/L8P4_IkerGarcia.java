/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l8p4_ikergarcia;
import java.util.Scanner;
/**
 *
 * @author CLT
 */
public class L8P4_IkerGarcia {
static Scanner leer = new Scanner (System.in);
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
                case 3:
                    break;
                default:{
                    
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
}