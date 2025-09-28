public class ArbolBinario {
    static class Nodo {
        int valor;
        Nodo izquierdo, derecho;

        public Nodo(int v) {
            valor = v;
            izquierdo = derecho = null;
        }}

        public static void main(String[] args) {
            Nodo raiz = new Nodo(10);
            raiz.izquierdo = new Nodo(5);
            raiz.derecho = new Nodo(15);

            System.out.println("Raiz:" + raiz.valor);
            System.out.println("Izquierdo:" + raiz.izquierdo.valor);
            System.out.println("Derecho:" + raiz.derecho.valor);
        }



    }