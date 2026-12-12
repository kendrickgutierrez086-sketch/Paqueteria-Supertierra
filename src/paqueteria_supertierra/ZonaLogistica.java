/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */



public class ZonaLogistica {
    private final String nombre;
    private final int capacidad;
    private final ListaEnlazada<Paquete> lista=new ListaEnlazada<>();

    public ZonaLogistica(String nombre, int capacidad) {
        this.nombre=nombre;
        this.capacidad=capacidad;
    }

    
    
    public synchronized void depositar(Paquete p) throws InterruptedException {
        while (lista.tamano()>=capacidad) {
            wait();
        }
        lista.agregar(p);
        notifyAll();
    }

    
    public synchronized Paquete tomar() throws InterruptedException {
        while (lista.estaVacia()) {
            wait();
        }
        Paquete p = mejor(0);
        lista.eliminar(p);
        notifyAll();
        return p;
    }

    
    public synchronized Paquete tomarDeRuta(int ruta, long esperaMs) throws InterruptedException {
        long limite = System.currentTimeMillis()+esperaMs;
        while (true) {
            Paquete p=mejor(ruta);
            if (p!=null) {
                lista.eliminar(p);
                notifyAll();
                return p;
            }
            long restante=limite-System.currentTimeMillis();
            if (restante<=0) {
                return null;
            }
            wait(restante);
        }
    }

    public synchronized void retirar(Paquete p) {
        lista.eliminar(p);
        notifyAll();
    }

    public synchronized void vaciar() {
        lista.vaciar();
        notifyAll();
    }

    
    
    private Paquete mejor(int ruta) {
        Paquete mejor=null;
        for (int i=0;i<lista.tamano(); i++) {
            Paquete p=lista.obtener(i);
            if (ruta!=0&&p.getRuta()!=ruta) {
                continue;
            }
            if (mejor==null||p.getPrioridad().getNivel()<mejor.getPrioridad().getNivel()) {
                mejor=p;
            }
        }
        return mejor;
    }

    public synchronized int tamano() {
        return lista.tamano();
    }

    public int getCapacidad() {
        return capacidad;
    }

    public String getNombre() {
        return nombre;
    }

    
    public synchronized String texto(int columnas) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lista.tamano(); i++) {
            sb.append(lista.obtener(i));
            sb.append((i + 1) % columnas == 0 ? "\n" : "   ");
        }
        return sb.toString();
    }
}
