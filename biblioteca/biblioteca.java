package biblioteca;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class biblioteca {
 
    private Semaphore listaEspera = new Semaphore(6);
    private Semaphore mutex = new Semaphore(1);
    private Semaphore huecosCarrito = new Semaphore(4);
    private Semaphore librosPendientes = new Semaphore(0);
    private Queue<Integer> carrito = new LinkedList<>();




    public void dejarLibro(int id) throws InterruptedException {
        huecosCarrito.acquire();
        mutex.acquire();
        carrito.add(id);
        mutex.release();
        System.out.println("Lector " + id + " deja su libro en el carrito.");
        librosPendientes.release();
    }

    public void colocarLibro() throws InterruptedException {
        librosPendientes.acquire();
        mutex.acquire();
        int id = carrito.remove();
        mutex.release();
        huecosCarrito.release();
        Thread.sleep((int) (Math.random() * 100));
        System.out.println("Bibliotecario coloca en la estantería el libro del lector " + id + ".");
    }





    public void entrar(int id){
            
            System.out.println("El lector " + id + " ha entrado a la biblioteca.");
       
    }

    public void buscarpuesto(){
        System.out.println("El lector está buscando un puesto.");
        try {
            listaEspera.acquire(); // Simulate time taken to find a seat
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void leer(int id){
        System.out.println("El lector " + id + " está leyendo.");
        try {
            Thread.sleep((int) (Math.random() * 600)); 
            dejarLibro(id); // After reading, the reader gives their book to the librarian
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void salir(int id){
        System.out.println("El lector " + id + " ha salido de la biblioteca.");
        listaEspera.release(); // Release the seat after reading
    }


}