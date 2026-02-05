/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploobserver;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author labesp
 */
public class Producto {
    private String nombre;
    private List<Menu> menus = new ArrayList<>();
 public Producto(String nombre) {
        this.nombre = nombre;
    }

    public void agregarCliente(Menu m) {
        menus.add(m);
       m.aclualizar(nombre);
    }

    public void mostrarClientesNotificados() {
        System.out.println("Clientes reserva a la receta " + nombre + ":");
        for (Menu m : menus) {
            System.out.println("- " + m.getnombre());
        }
    
        }
}