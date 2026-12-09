package biblioteca;
import java.util.concurrent.Semaphore;

public class biblioteca {
 
    private Semaphore listaEspera = new Semaphore(6);
    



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
            Thread.sleep((int) (Math.random() * 600)); // Simulate time taken to read
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void salir(int id){
        System.out.println("El lector " + id + " ha salido de la biblioteca.");
        listaEspera.release(); // Release the seat after reading
    }


}