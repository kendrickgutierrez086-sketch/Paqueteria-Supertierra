/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public class Repartidor extends Thread {

    private final Centro centro;
    private final int id;
    private final String nombre;
    private final int capacidad;
    private final int ruta;
    private final ListaEnlazada<Paquete> carga = new ListaEnlazada<>();
    private volatile EstadoRepartidor estado = EstadoRepartidor.DISPONIBLE;
    private volatile int cargados = 0;

    public Repartidor(Centro centro, int id, int capacidad) {
        super("Repartidor " + id);
        this.centro=centro;
        this.id=id;
        this.nombre="Repartidor "+id;
        this.capacidad=capacidad;
        this.ruta=id; 
    }

    @Override
    public void run() {
        try {
            while (centro.isActivo()) {
                centro.esperarSiPausado();
                cargar();
                salirARuta();
            }
        } catch (InterruptedException e) {
        }
    }

    
    private void cargar() throws InterruptedException {
        estado=EstadoRepartidor.DISPONIBLE;
        while (carga.tamano() < capacidad) {
            centro.esperarSiPausado();
            long espera=carga.estaVacia() ? 1000 : 5000;
            Paquete p=centro.expedicion.tomarDeRuta(ruta, espera);
            if (p==null) {
                if (!carga.estaVacia()) {
                    break;
                }
                continue;
            }
            estado=EstadoRepartidor.CARGANDO;
            carga.agregar(p);
            cargados=carga.tamano();
            centro.log(p.getCodigo()+" asignado a "+nombre);
        }
    }

    private void salirARuta() throws InterruptedException {
        for (int i=0; i<carga.tamano(); i++) {
            Paquete p=carga.obtener(i);
            p.cambiarEstado(EstadoPaquete.EN_REPARTO);
            centro.reparto.depositar(p);
        }
        centro.log(nombre+" sale a Ruta " + ruta + " con " + carga.tamano() + " paquetes");
        estado = EstadoRepartidor.EN_RUTA;
        Thread.sleep(3000);

        estado = EstadoRepartidor.ENTREGANDO;
        while (!carga.estaVacia()) {
            Paquete p = carga.obtener(0);
            entregar(p);
            carga.eliminarPrimero();
            cargados = carga.tamano();
        }

        estado = EstadoRepartidor.REGRESANDO;
        Thread.sleep(2000);
        estado = EstadoRepartidor.DISPONIBLE;
    }

    
    private void entregar(Paquete p) throws InterruptedException {
        while (true) {
            Thread.sleep(1000);
            if (Math.random() < Centro.PROB_AUSENTE) {
                p.sumarIntento();
                centro.log(p.getCodigo() + " intento " + p.getIntentos() + " -> cliente ausente");
                if (p.getIntentos() >= 3) {
                    p.cambiarEstado(EstadoPaquete.DEVUELTO);
                    centro.reparto.retirar(p);
                    centro.devueltos.depositar(p);
                    centro.paqueteDevuelto();
                    centro.log(p.getCodigo() + " DEVUELTO");
                    return;
                }
                p.cambiarEstado(EstadoPaquete.NUEVO_INTENTO);
                p.cambiarEstado(EstadoPaquete.EN_REPARTO);
            } else {
                p.cambiarEstado(EstadoPaquete.ENTREGADO);
                centro.reparto.retirar(p);
                centro.entregados.depositar(p);
                centro.paqueteEntregado(p, id);
                centro.log(p.getCodigo() + " entregado por " + nombre);
                return;
            }
        }
    }

    public String resumen() {
        return "<html><b>" + nombre + "</b> (Ruta " + ruta + ")<br>"
                + estado + "<br>"
                + "Carga: " + cargados + "/" + capacidad + (cargados >= capacidad ? " LLENO" : "") + "<br>"
                + "Entregados: " + centro.getEntregadosDe(id) + "</html>";
    }
}
