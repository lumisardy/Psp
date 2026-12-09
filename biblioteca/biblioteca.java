package biblioteca;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class biblioteca {
 
    private Semaphore listaEspera = new Semaphore(6);
    private Semaphore mutex = new Semaphore(1);
    private Semaphore fichasPendientes = new Semaphore(0);
    private Queue<Integer> fichas = new LinkedList<>();




    public void archivarFicha(){

        try{
            fichasPendientes.acquire();
            mutex.acquire();
            int id = fichas.poll();
            mutex.release();
            System.out.println("El bibliotecario ha archivado la ficha del lector " + id);

        }catch(Exception e){
            e.printStackTrace();
        }


    }

    public void agregarFicha(int id){
        try{
            mutex.acquire();
            fichas.add(id);
            System.out.println("El lector " + id + " ha entregado su ficha al bibliotecario.");
            mutex.release();
            fichasPendientes.release();
        }catch(Exception e){
            e.printStackTrace();
        }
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
            agregarFicha(id); // After reading, the reader gives their card to the librarian
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void salir(int id){
        System.out.println("El lector " + id + " ha salido de la biblioteca.");
        listaEspera.release(); // Release the seat after reading
    }


}