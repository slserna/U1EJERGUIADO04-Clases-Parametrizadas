/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
class Buho extends animal implements Mascota{
    public Buho (String nombre, int edad){
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
         System.out.println("Soy un Buho llamado \"" + nombre + "\", tengo " + edad + " años.");
         System.out.println("Ho huhuhu hoo");
    }

    @Override
    public void moverse() {
        System.out.println("Vuela vuela");
    }

  
    public void jugar() {
        System.out.println("Giro la cabezaa");
    }
}
