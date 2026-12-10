package lavanderia;
import java.util.concurrent.Semaphore;

public class lavanderia {
       private Semaphore lavadoras;
       private Semaphore secadoras;
       private Semaphore cesta;
       
       private Semaphore solicitudCodigo;
       private Semaphore codigoGenerado;

       public lavanderia() {
              lavadoras = new Semaphore(5);
              secadoras = new Semaphore(3);
              cesta = new Semaphore(1);
                solicitudCodigo = new Semaphore(0);
                codigoGenerado = new Semaphore(0);
       }

       public void entrar() throws InterruptedException {
              System.out.println("Cliente entra en la lavandería.");
       }
       public void cogerLavadora() throws InterruptedException {
              lavadoras.acquire();
       }
       public void esperarLavadora() throws InterruptedException {
            
            Thread.sleep(100);
              
       }

       public void buscarCesta() throws InterruptedException {
              cesta.acquire();
       }

       public void dejarLavadora() {
              lavadoras.release();
       }

       public void buscarSecadora() throws InterruptedException {
              secadoras.acquire();
       }

       public void dejarCesta() {
              cesta.release();
       }

       public void esperarSecadora() throws InterruptedException {
              Thread.sleep(100);
       }

       public void dejarSecadora() {
              secadoras.release();
       }
}
