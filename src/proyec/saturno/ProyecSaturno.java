/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyec.saturno;

/**
 *
 * @author B12
 */
public class ProyecSaturno {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Objeto 1
        saturno saturno1 = new saturno(116460, 83, 1427, "Hidrógeno y Helio", 7);
        saturno1.mostrarInformacion();
        saturno1.rotar();
        System.out.println("Volumen de saturno1: " + saturno1.calcularVolumen() + " km³");
        System.out.println("---------------------------------------------------");

        // Objeto 2
        saturno saturno2 = new saturno(120000, 85, 1500, "Hidrógeno, Helio y Metano", 8);
        saturno2.mostrarInformacion();
        saturno2.orbitar();
        saturno2.descubrirNuevaLuna();
        System.out.println("Volumen de saturno2: " + saturno2.calcularVolumen() + " km³");
        System.out.println("---------------------------------------------------");

        // Objeto 3
        saturno saturno3 = new saturno(110000, 90, 1400, "Principalmente Hidrógeno", 6);
        saturno3.mostrarInformacion();
        saturno3.rotar();
        saturno3.descubrirNuevaLuna();
        saturno3.descubrirNuevaLuna(); // agregar otra más
        System.out.println("Volumen de saturno3: " + saturno3.calcularVolumen() + " km³");
        System.out.println("---------------------------------------------------");
    }
    }
    

