public class ListaEnlazada {
    static class Nodo {
        int dato;
        Nodo siguiente;
        public Nodo(int d) {
            dato = d;
            siguiente = null;
        }}

        Nodo cabeza;

        public void insertar(int d) {
            Nodo nuevo = new Nodo(d);
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }

        public void mostrar() {
            Nodo actual = cabeza;
            while (actual != null) {
                System.out.print(actual.dato + "->");
                actual = actual.siguiente;
            }
            System.out.println("NULL");
        }

        public static void main(String[] args) {    
            ListaEnlazada lista = new ListaEnlazada();
            lista.insertar(1);
            lista.insertar(2);
            lista.insertar(3);
            lista.insertar(4);
            lista.insertar(5);
            lista.insertar(6);
            lista.insertar(7);
            lista.insertar(8);
            lista.insertar(9);
            lista.mostrar();
        }}








