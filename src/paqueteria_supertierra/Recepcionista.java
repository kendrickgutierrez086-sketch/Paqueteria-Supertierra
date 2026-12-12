/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */


public class Recepcionista extends Thread {

    private static final String[] CLIENTES={"Carlos Carson", "David Martinez", "Luis Gutierrez", "Nima Lee", "Anabelle Lee", "Allan Lee", "Roman", "Bear Gotline"};
    private static final String[] CIUDADES={"Night City", "Miami", "Santa Rita","San Pedro", "Colonia Opiniones"};
    private static final String[] CALLES={"Calle uno", "Av. Cualquiera", "Calle Atascon","Helm Street", "Via pecado"};
    private final Centro centro;

    public Recepcionista(Centro centro) {
        super("Recepcionista");
        this.centro=centro;
    }

    @Override
    public void run() {
        try {
            while (centro.isActivo()) {
                centro.esperarSiPausado();
                Thread.sleep(1000+(int)(Math.random()*1000));
                Paquete p=generar();
                centro.recepcion.depositar(p);
                centro.paqueteGenerado();
                centro.log(p.getCodigo() + " recibido (" + p.getPrioridad() + ", " + p.getPeso() + " kg)");
            }
        } catch (InterruptedException e) {
           
        }
    }

    private Paquete generar() {
        String cliente=CLIENTES[(int) (Math.random()*CLIENTES.length)];
        String ciudad=CIUDADES[(int) (Math.random()*CIUDADES.length)];
        String direccion=CALLES[(int) (Math.random()*CALLES.length)] + " " + (1 + (int) (Math.random() * 200));
        double peso=Math.round((0.1+Math.random()*9.9)*10)/10.0;
        double r=Math.random();
        Prioridad prioridad;
        if (r<0.10) {
            prioridad=Prioridad.URGENTE;
        } else if (r<0.30) {
            prioridad=Prioridad.ALTA;
        } else if (r<0.80) {
            prioridad=Prioridad.NORMAL;
        } else {
            prioridad=Prioridad.BAJA;
        }
        return new Paquete(cliente, direccion, ciudad, peso, prioridad);
    }
}
