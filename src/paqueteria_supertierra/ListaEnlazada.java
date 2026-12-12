/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Paqueteria_Supertierra;
/**Laboratorio de programacion II
 *12/12/2026
 * Kendrick Joad Gutierrez Maldonado 22611069
 */

public class ListaEnlazada<T> {

    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int tamano;

    
    public void agregar(T dato) {
        Nodo<T> nuevo=new Nodo<>(dato);
        if (cabeza==null) {
            cabeza=nuevo;
        } else {
            cola.siguiente = nuevo;
        }
        cola = nuevo;
        tamano++;
    }

    public boolean eliminar(T dato) {
        Nodo<T> anterior=null;
        Nodo<T> actual=cabeza;
        while (actual!=null) {
            if (actual.dato.equals(dato)) {
                if (anterior==null) {
                    cabeza=actual.siguiente;
                } else {
                    anterior.siguiente=actual.siguiente;
                }
                if (actual==cola) {
                    cola=anterior;
                }
                tamano--;
                return true;
            }
            anterior=actual;
            actual=actual.siguiente;
        }
        return false;
    }

    public T eliminarPrimero() {
        if (cabeza==null) {
            return null;
        }
        T dato=cabeza.dato;
        cabeza=cabeza.siguiente;
        if (cabeza==null) {
            cola=null;
        }
        tamano--;
        return dato;
    }

    
    
    
    
    
    
    
    
    
    public int buscar(T dato) {
        int i=0;
        for (Nodo<T> a=cabeza;a!=null;a=a.siguiente) {
            if (a.dato.equals(dato)){
                return i;
            }
            i++;
        }
        return -1;
    }

    
    
    public T obtener(int indice) {
        if (indice<0||indice>=tamano) {
            return null;
        }
        Nodo<T> actual=cabeza;
        for (int i=0;i<indice;i++) {
            actual=actual.siguiente;
        }
        return actual.dato;
    }

    
    
    public String recorrer(String separador) {
        StringBuilder sb=new StringBuilder();
        for (Nodo<T> a=cabeza;a!=null;a=a.siguiente) {
            sb.append(a.dato);
            if (a.siguiente!=null) {
                sb.append(separador);
            }
        }
        return sb.toString();
    }

    public int tamano() {
        return tamano;
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public void vaciar() {
        cabeza = null;
        cola = null;
        tamano = 0;
    }
}
