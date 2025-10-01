/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyec.saturno;

/**
 *
 * @author B12
 */


public class saturno {
    // ---------- Atributos ----------
    private double diametro;        // en km
    private int numeroLunas;        // cantidad de lunas conocidas
    private double distanciaSol;    // en millones de km
    private String composicion;     // composición de gases
    private int cantidadAnillos;    // número de anillos principales

    // ---------- Constructor ----------
    public saturno(double diametro, int numeroLunas, double distanciaSol, String composicion, int cantidadAnillos) {
        this.diametro = diametro;
        this.numeroLunas = numeroLunas;
        this.distanciaSol = distanciaSol;
        this.composicion = composicion;
        this.cantidadAnillos = cantidadAnillos;
    }

    // ---------- Getters & Setters ----------
    public double getDiametro() {
        return diametro;
    }

    public void setDiametro(double diametro) {
        this.diametro = diametro;
    }

    public int getNumeroLunas() {
        return numeroLunas;
    }

    public void setNumeroLunas(int numeroLunas) {
        this.numeroLunas = numeroLunas;
    }

    public double getDistanciaSol() {
        return distanciaSol;
    }

    public void setDistanciaSol(double distanciaSol) {
        this.distanciaSol = distanciaSol;
    }

    public String getComposicion() {
        return composicion;
    }

    public void setComposicion(String composicion) {
        this.composicion = composicion;
    }

    public int getCantidadAnillos() {
        return cantidadAnillos;
    }

    public void setCantidadAnillos(int cantidadAnillos) {
        this.cantidadAnillos = cantidadAnillos;
    }

    // ---------- Métodos ----------
    public void rotar() {
        System.out.println("Saturno está rotando rápidamente sobre su eje.");
    }

    public void orbitar() {
        System.out.println("Saturno orbita alrededor del Sol a una distancia de " + distanciaSol + " millones de km.");
    }

    public void mostrarInformacion() {
        System.out.println("Saturno -> Diametro: " + diametro + " km, Lunas: " + numeroLunas +
                           ", Distancia al Sol: " + distanciaSol + " millones de km, " +
                           "Composición: " + composicion + ", Anillos: " + cantidadAnillos);
    }

    public void descubrirNuevaLuna() {
        numeroLunas++;
        System.out.println("¡Se descubrió una nueva luna! Ahora Saturno tiene " + numeroLunas + " lunas.");
    }

    public double calcularVolumen() {
        // Fórmula aproximada volumen de una esfera: (4/3) * ? * r³
        double radio = diametro / 2;
        double volumen = (4.0/3.0) * Math.PI * Math.pow(radio, 3);
        return volumen;
    }
}
