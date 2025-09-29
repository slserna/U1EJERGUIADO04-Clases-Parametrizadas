/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
 class Perro extends animal implements Mascota{
    public Perro (String nombre, int edad){
        super(nombre, edad);
    }

    @Override
    public void hacerSonido() {
         System.out.println("Soy un Perro llamado \"" + nombre + "\", tengo " + edad + " años.");
        System.out.println("Guau guau! Estoy corriendo.");
    }

    @Override
    public void moverse() {
        System.out.println("*corre corre*");
    }

    public void jugar() {
        System.out.println("juega y juega con la pelota");
    }
}
