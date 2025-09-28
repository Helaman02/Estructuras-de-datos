import java.util.LinkedList;
import java.util.Queue;
    public class Cola {
        public static void main(String[] args) {
            Queue<String> cola = new LinkedList<>();
            cola.add("Juan");
            cola.add("Pedro");
            cola.add("Maria");
            cola.add("Luis");
            System.out.println("Elemento removido: " + cola.remove()); //elimina el primero
            System.out.println(cola);
        }
    }