/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrotemperaturas;

/**
 *
 * @author 8USER
 */
public class RegistroTemperaturas {
    public static void main(String[] args) {
        String[] ciudades = {"Madrid", "Barcelona"};
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        int numSemanas = 2;
        int numDias = dias.length;
        int numCiudades = ciudades.length;
        
        double[][][] temperaturas = new double[numCiudades][numDias][numSemanas];
        
        for (int ciudad = 0; ciudad < numCiudades; ciudad++) {
            for (int dia = 0; dia < numDias; dia++) {
                for (int semana = 0; semana < numSemanas; semana++) {
                    temperaturas[ciudad][dia][semana] = 15 + Math.random() * 20;
                }
            }
        }
        
        System.out.println("=== REGISTRO DE TEMPERATURAS DIARIAS ===");
        System.out.println("========================================");
        
        for (int ciudad = 0; ciudad < numCiudades; ciudad++) {
            System.out.println("\nCIUDAD: " + ciudades[ciudad]);
            System.out.println("----------------------------------------");
            
            for (int semana = 0; semana < numSemanas; semana++) {
                double suma = 0;
                
                for (int dia = 0; dia < numDias; dia++) {
                    suma += temperaturas[ciudad][dia][semana];
                }
                
                double promedio = suma / numDias;
                System.out.printf("Semana %d: %.2f°C%n", (semana + 1), promedio);
            }
        }
    }
}
