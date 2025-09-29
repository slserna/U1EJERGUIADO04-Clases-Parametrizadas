/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author 12241
 */
public class MainZoo {
     public static void main(String[] args) {
        animal[] zoo = new animal[3];
        zoo[0] = new Perro("Lentes", 5);
        zoo[1] = new Zorro("Tod", 3);
        zoo[2] = new Buho("Buhito", 2);
        
         for (animal animal : zoo) {
            animal.hacerSonido();
            animal.moverse();
            if (animal instanceof Mascota) {
                ((Mascota) animal).jugar();
            }
            System.out.println("__");
        }
    }
}