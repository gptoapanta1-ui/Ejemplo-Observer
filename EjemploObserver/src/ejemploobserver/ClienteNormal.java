/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploobserver;

/**
 *
 * @author labesp
 */
public class ClienteNormal implements Menu{
    private String nombre;

    public ClienteNormal(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void aclualizar(String receta) {
        
     System.out.println(nombre + " recibió el menú:");
        System.out.println(receta);
        System.out.println();
    }

    @Override
    public String getnombre() {
     return nombre;
    }
}
