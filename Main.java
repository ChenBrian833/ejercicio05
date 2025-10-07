/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 5 - Polimorfismo - Procesos
 * 
 * Brian Bolaños, 24846
 * Ciclo 2, 2025

 */
public class Main {
    
    /**
     * Método principal
     * @param args Argumentos de línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("\n¡Bienvenido al Simulador de Sistema Operativo!");
        System.out.println("Autor: Brian Bolaños - UVG 2025\n");
        
        ProcessController controller = new ProcessController();
        controller.start();
    }
}