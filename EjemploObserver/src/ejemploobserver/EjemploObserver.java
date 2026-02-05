/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejemploobserver;

import java.util.Scanner;

/**
 *
 * @author labesp
 */
public class EjemploObserver {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int opcion;
        Producto producto= null;
       
        do{
            System.out.println("--- RECETA ---");
            System.out.println("1. Sopa de verduras");
            System.out.println("2. Agregar Cliente");
            System.out.println("3. Ver Clientes Notificados");
            System.out.println("4. Salir");
            System.out.println("Ingrese una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            
            
            switch(opcion){
                case 1:
                    producto = new Producto("Sopa de verduras");
                    System.out.println(" Producto creado");
                    break;
                  
                case 2:
                    
                    if (producto == null) {
                        System.out.println("Primero cree un producto");
                        break;
                    }
                    System.out.print("Ingrese el nombre del Cliente: ");
                    String cliente = sc.nextLine();
                    producto.agregarCliente(new ClienteNormal(cliente));
                    break;
                    
                case 3:
                    if (producto == null) {
                        System.out.println("No hay producto creado");
                        break;
                    }
                    producto.mostrarClientesNotificados();
                    break;
                    
                case 4:break;
                default:
                    System.out.println("No existe esa opcion");
              
        }}while(opcion !=4);
    }
    
}
