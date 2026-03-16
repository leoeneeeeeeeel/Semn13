/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semn13;
import java.util.Scanner;
/**
 *
 * @author sebas
 */
public class Semn13 {
    public static void main (String[] args) {
        
        double nota1 =7;
        double nota2 =8;
        
        double resultado = calcularPromedio(nota1, nota2);
        
        System.out.println("El promedio de las notas es: " + resultado);
    }
//Método que recibe dos parametros y retorna al promedio
    public static double calcularPromedio(double nota1, double nota2) {
        double promedio = (nota1 + nota2) / 2;
        return promedio; 
    }
}
