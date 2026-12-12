/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */





public class Trabajador extends Thread {

    public static final int ALMACENAR=1;
    public static final int CLASIFICAR=2;
    public static final int EMPAQUETAR=3;
    public static final int EXPEDIR=4;

    private final Centro centro;
    private final int tipo;
    private final String nombre;
    private volatile Paquete actual;

    public Trabajador(Centro centro, int tipo, String nombre) {
        super(nombre);
        this.centro=centro;
        this.tipo=tipo;
        this.nombre=nombre;
    }

    @Override
    public void run() {
        try {
            while (centro.isActivo()) {
                centro.esperarSiPausado();
                switch (tipo) {
                    case ALMACENAR->almacenar();
                    case CLASIFICAR->clasificar();
                    case EMPAQUETAR->empaquetar();
                    case EXPEDIR->expedir();
                }
            }
        } catch (InterruptedException e) {
        
        }
    }

    
    private void almacenar() throws InterruptedException {
        Paquete p=centro.recepcion.tomar();
        actual=p;
        p.cambiarEstado(EstadoPaquete.ALMACENADO);
        Thread.sleep(500);
        centro.almacen.depositar(p);
        centro.log(p.getCodigo() + " almacenado");
        actual=null;
    }

    
    private void clasificar() throws InterruptedException {
        Paquete p=centro.almacen.tomar();
        actual=p;
        centro.log(p.getCodigo() + " tomado por " + nombre);
        p.cambiarEstado(EstadoPaquete.CLASIFICANDO);
        Thread.sleep(1000 + (int) (Math.random() * 1000));
        p.setRuta(rutaPara(p.getCiudad()));
        p.cambiarEstado(EstadoPaquete.CLASIFICADO);
        centro.clasificacion.depositar(p);
        centro.log(p.getCodigo() + " clasificado -> Ruta "+p.getRuta());
        actual=null;
    }

   
    
    private void empaquetar() throws InterruptedException {
        Paquete p=centro.clasificacion.tomar();
        actual=p;
        p.cambiarEstado(EstadoPaquete.EMPAQUETANDO);
        double kg=p.getPeso();
        Thread.sleep(kg<=2? 1000:(kg<=5? 2000:3000));
        p.cambiarEstado(EstadoPaquete.EMPAQUETADO);
        centro.empaquetado.depositar(p);
        centro.log(p.getCodigo() + " empaquetado por " + nombre);
        actual=null;
    }

    
    private void expedir() throws InterruptedException {
        Paquete p=centro.empaquetado.tomar();
        actual=p;
        p.cambiarEstado(EstadoPaquete.EN_EXPEDICION);
        Thread.sleep(300);
        centro.expedicion.depositar(p);
        centro.log(p.getCodigo()+" en expedicion (Ruta "+p.getRuta()+")");
        actual=null;
    }

    public static int rutaPara(String ciudad) {
        switch (ciudad) {
            case "Night City":
            case "Miami":
                return 1;
            case "Santa Rita":
                return 2;
            case "San Pedro":
                return 3;
            default:
                return 4;
        }
    }

    public String resumen() {
        Paquete p=actual;
        return nombre+" -> "+(p==null ? "libre":p.toString());
    }
}
