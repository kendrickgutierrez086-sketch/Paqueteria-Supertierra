/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public enum EstadoPaquete {
    RECIBIDO,
    ALMACENADO,
    CLASIFICANDO,
    CLASIFICADO,
    EMPAQUETANDO,
    EMPAQUETADO,
    EN_EXPEDICION,
    EN_REPARTO,
    NUEVO_INTENTO,
    ENTREGADO,
    DEVUELTO;

    public boolean puedePasarA(EstadoPaquete destino) {
        return switch (this) {
            case RECIBIDO->destino==ALMACENADO;
            case ALMACENADO->destino==CLASIFICANDO;
            case CLASIFICANDO->destino==CLASIFICADO;
            case CLASIFICADO->destino==EMPAQUETANDO;
            case EMPAQUETANDO->destino==EMPAQUETADO;
            case EMPAQUETADO->destino==EN_EXPEDICION;
            case EN_EXPEDICION->destino==EN_REPARTO;
            case EN_REPARTO->destino==ENTREGADO || destino==NUEVO_INTENTO || destino==DEVUELTO;
            case NUEVO_INTENTO -> destino==EN_REPARTO;
            default->false;
        };
    }
}
