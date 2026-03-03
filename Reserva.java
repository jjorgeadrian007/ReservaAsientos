/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reserva;
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Reserva {

    public static void main(String[] args) {
        int[][] asientos = new int[3][4];
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese fila (0 a 2): ");
        int f = scanner.nextInt();
        System.out.print("Ingrese columna (0 a 3): ");
        int c = scanner.nextInt();
        asientos[f][c] = 1;
        System.out.println("Estado de la sala:");
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                System.out.print(asientos[i][j] + " ");
            }
            System.out.println(); 
        }
        scanner.close();
    }
    
}
