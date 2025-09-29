/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
class Zorro extends animal implements Mascota{
    public Zorro (String nombre, int edad){
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
         System.out.println("Soy un Zorro llamado \"" + nombre + "\", tengo " + edad + " años.");
        System.out.println("Ring ding! ring ding!");
    }

    @Override
    public void moverse() {
        System.out.println("corre en sigiloso.");
    }

   
    public void jugar() {
        System.out.println("esta escondido");
    }
    
}
