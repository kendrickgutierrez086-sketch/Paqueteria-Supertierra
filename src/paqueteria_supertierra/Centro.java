/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public class Centro {

    public static final int RUTAS=4;
    public static final double PROB_AUSENTE=0.35;

    public final ZonaLogistica recepcion =new ZonaLogistica("Recepción", 10);
    public final ZonaLogistica almacen =new ZonaLogistica("Almacén", 20);
    public final ZonaLogistica clasificacion= new ZonaLogistica("Clasificación", 10);
    public final ZonaLogistica empaquetado =new ZonaLogistica("Empaquetado", 8);
    public final ZonaLogistica expedicion=new ZonaLogistica("Expedición", 15);
    public final ZonaLogistica reparto=new ZonaLogistica("Reparto", 100);
    public final ZonaLogistica entregados=new ZonaLogistica("Entregados", 1000000);
    public final ZonaLogistica devueltos=new ZonaLogistica("Devueltos", 1000000);

    
    
    
    private final ListaEnlazada<Thread> hilos=new ListaEnlazada<>();
    private Recepcionista recepcionista;
    private Trabajador almacenista;
    private Trabajador[] clasificadores;
    private Trabajador[] empaquetadores;
    private Trabajador expedidor;
    private Repartidor[] repartidores;

   
    private volatile boolean activo=false;
    private boolean pausado=false;

    
    private final ListaEnlazada<String> registro=new ListaEnlazada<>();
    private int generados=0;
    private int totalEntregados=0;
    private int totalDevueltos=0;
    private double sumaTiempos=0;
    private final int[] porRepartidor=new int[RUTAS+1];

    public Centro() {
        crearHilos();
    }

    // ¿?
    private void crearHilos() {
        Trabajador[] clas=new Trabajador[3];
        for (int i=0;i<clas.length;i++) {
            clas[i]=new Trabajador(this, Trabajador.CLASIFICAR, "Clasificador "+(i+1));
        }
        Trabajador[] empa=new Trabajador[2];
        for (int i=0;i<empa.length;i++) {
            empa[i]=new Trabajador(this, Trabajador.EMPAQUETAR, "Empaquetador " + (i + 1));
        }
        int[] capacidades={5, 4, 6, 5};
        Repartidor[] reps = new Repartidor[RUTAS];
        for (int i=0;i<RUTAS; i++) {
            reps[i]=new Repartidor(this, i + 1, capacidades[i]);
        }
        Recepcionista recep=new Recepcionista(this);
        Trabajador alma=new Trabajador(this, Trabajador.ALMACENAR, "Almacenista");
        Trabajador expe=new Trabajador(this, Trabajador.EXPEDIR, "Expedidor");

        hilos.vaciar();
        hilos.agregar(recep);
        hilos.agregar(alma);
        for (Trabajador t : clas) {
            hilos.agregar(t);
        }
        for (Trabajador t : empa) {
            hilos.agregar(t);
        }
        hilos.agregar(expe);
        for (Repartidor r : reps) {
            hilos.agregar(r);
        }

        recepcionista=recep;
        almacenista=alma;
        clasificadores=clas;
        empaquetadores=empa;
        expedidor=expe;
        repartidores=reps;
    }

    public void iniciar() {
        if (activo) {
            return;
        }
        activo = true;
        reanudar();
        log("Simulación iniciada");
        for (int i = 0; i < hilos.tamano(); i++) {
            hilos.obtener(i).start();
        }
    }

    public synchronized void pausar() {
        if (activo && !pausado) {
            pausado = true;
            log("Simulación en pausa");
        }
    }

    public synchronized void reanudar() {
        if (pausado) {
            pausado = false;
            notifyAll();
            log("Simulación reanudada");
        }
    }

    public void detener() {
        if (!activo) {
            return;
        }
        activo=false;
        reanudar();
        for (int i=0; i<hilos.tamano(); i++) {
            hilos.obtener(i).interrupt();
        }
        for (int i=0;i<hilos.tamano(); i++) {
            try {
                hilos.obtener(i).join();
            } catch (InterruptedException e) {
            }
        }
        log("Simulación detenida");
        crearHilos();
    }

    public void reiniciar() {
        detener();
        recepcion.vaciar();
        almacen.vaciar();
        clasificacion.vaciar();
        empaquetado.vaciar();
        expedicion.vaciar();
        reparto.vaciar();
        entregados.vaciar();
        devueltos.vaciar();
        synchronized (this) {
            registro.vaciar();
            generados = 0;
            totalEntregados = 0;
            totalDevueltos = 0;
            sumaTiempos = 0;
            for (int i = 0; i < porRepartidor.length; i++) {
                porRepartidor[i] = 0;
            }
        }
        Paquete.reiniciarContador();
        iniciar();
    }

    public boolean isActivo() {
        return activo;
    }

    public synchronized void esperarSiPausado() throws InterruptedException {
        while (pausado) {
            wait();
        }
    }

    public synchronized void log(String mensaje) {
        String hora = String.format("%tT", java.time.LocalTime.now());
        registro.agregar(hora + " | " + mensaje);
        if (registro.tamano() > 150) {
            registro.eliminarPrimero();
        }
    }

    public synchronized String textoRegistro() {
        return registro.recorrer("\n");
    }

    public synchronized void paqueteGenerado() {
        generados++;
    }

    public synchronized void paqueteEntregado(Paquete p, int idRepartidor) {
        totalEntregados++;
        porRepartidor[idRepartidor]++;
        sumaTiempos += p.tiempoTotal();
    }

    public synchronized void paqueteDevuelto() {
        totalDevueltos++;
    }

    public synchronized int getEntregadosDe(int idRepartidor) {
        return porRepartidor[idRepartidor];
    }

    public synchronized String textoEstadisticas() {
        int pendientes = recepcion.tamano();
        int enProceso = generados - totalEntregados - totalDevueltos - pendientes;
        double promedio = totalEntregados == 0 ? 0 : sumaTiempos / totalEntregados;
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("Paquetes generados: %d%n", generados));
        sb.append(String.format("Entregados:         %d%n", totalEntregados));
        sb.append(String.format("Devueltos:          %d%n", totalDevueltos));
        sb.append(String.format("En proceso:         %d%n", enProceso));
        sb.append(String.format("Pendientes:         %d%n%n", pendientes));
        sb.append(String.format("Tiempo promedio:    %.1f s%n%n", promedio));
        for (int i = 1; i <= RUTAS; i++) {
            sb.append(String.format("Repartidor %d:       %d%n", i, porRepartidor[i]));
        }
        return sb.toString();
    }

    public Repartidor[] getRepartidores() {
        return repartidores;
    }

    public String textoTrabajadores() {
        StringBuilder sb = new StringBuilder();
        sb.append(almacenista.resumen()).append("\n");
        for (Trabajador t : clasificadores) {
            sb.append(t.resumen()).append("\n");
        }
        for (Trabajador t : empaquetadores) {
            sb.append(t.resumen()).append("\n");
        }
        sb.append(expedidor.resumen());
        return sb.toString();
    }
}
