/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;

/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public enum Prioridad {
    URGENTE(0, 'U'),
    ALTA(1, 'A'),
    NORMAL(2, 'N'),
    BAJA(3, 'B');

    private final int nivel;
    private final char letra;

    Prioridad(int nivel, char letra) {
        this.nivel=nivel;
        this.letra=letra;
    }

    public int getNivel() {
        return nivel;
    }

    public char getLetra() {
        return letra;
    }
}
