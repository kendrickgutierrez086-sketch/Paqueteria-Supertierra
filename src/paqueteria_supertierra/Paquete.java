/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public class Paquete {

    private static int contador = 0;

    private final String codigo;
    private final String cliente;
    private final String direccion;
    private final String ciudad;
    private final double peso;
    private final Prioridad prioridad;
    private EstadoPaquete estado = EstadoPaquete.RECIBIDO;
    private int ruta = 0;
    private int intentos = 0;
    private final long creadoEn = System.currentTimeMillis();
    private long finalizadoEn = 0;

    public Paquete(String cliente, String direccion, String ciudad, double peso, Prioridad prioridad) {
        this.codigo=String.format("PKG-%03d", siguienteNumero());
        this.cliente=cliente;
        this.direccion=direccion;
        this.ciudad=ciudad;
        this.peso=peso;
        this.prioridad=prioridad;
    }

    private static synchronized int siguienteNumero() {
        contador++;
        return contador;
    }

    public static synchronized void reiniciarContador() {
        contador = 0;
    }

    public synchronized void cambiarEstado(EstadoPaquete nuevo) {
        if (!estado.puedePasarA(nuevo)) {
            throw new IllegalStateException(codigo + ": transicion invalida " + estado + " -> " + nuevo);
        }
        estado = nuevo;
        if (nuevo == EstadoPaquete.ENTREGADO || nuevo == EstadoPaquete.DEVUELTO) {
            finalizadoEn = System.currentTimeMillis();
        }
    }

    public synchronized void sumarIntento() {
        intentos++;
    }

    public synchronized void setRuta(int ruta) {
        this.ruta = ruta;
    }

    public synchronized EstadoPaquete getEstado() {
        return estado;
    }

    public synchronized int getRuta() {
        return ruta;
    }

    public synchronized int getIntentos() {
        return intentos;
    }

    
    
    public synchronized double tiempoTotal() {
        return (finalizadoEn - creadoEn) / 1000.0;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public double getPeso() {
        return peso;
    }

    public Prioridad getPrioridad() {
        return prioridad;
    }

    @Override
    public String toString() {
        String texto = codigo + " [" + prioridad.getLetra() + "]";
        int r = getRuta();
        if (r > 0) {
            texto += " R" + r;
        }
        return texto;
    }
}
