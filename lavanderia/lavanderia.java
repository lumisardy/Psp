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

        public void llegar(){

            System.out.println("Cliente ha llegado a la lavandería.");

        }

        public void buscarLavadora() throws InterruptedException {
            lavadoras.acquire();
            System.out.println("Cliente ha conseguido una lavadora.");
        }
        public void esperarLavadora() throws InterruptedException {
            System.out.println("Cliente está usando la lavadora.");
            Thread.sleep((int) (Math.random() * 300)); // Simula el tiempo de lavado
            System.out.println("Cliente ha terminado de usar la lavadora.");
           
        }

        public void buscarCesta() throws InterruptedException {
            cesta.acquire();
            System.out.println("Cliente ha conseguido la cesta.");
        }
        public void quitarLavadora() {
            lavadoras.release();
            System.out.println("Cliente ha liberado la lavadora.");
        }

        public void solicitarCodigo(int idCliente) {
            System.out.println("Cliente " + idCliente + " solicita código de activación.");
            solicitudCodigo.release();
        }

        public void esperarSolicitud() throws InterruptedException {
            solicitudCodigo.acquire();
            System.out.println("Empleado ha recibido la solicitud de código.");
        }

        public void generarCodigo() throws InterruptedException {
            System.out.println("Empleado ha generado el código de activación.");
            codigoGenerado.release();
        }
        public void esperarCodigo() throws InterruptedException {
            codigoGenerado.acquire();
            System.out.println("Cliente ha recibido el código de activación.");
        }

        public void buscarSecadora() throws InterruptedException {
            secadoras.acquire();
            System.out.println("Cliente ha conseguido una secadora.");
        }
        public void dejarCesta() {
            cesta.release();
            System.out.println("Cliente ha liberado la cesta.");
        }
        public void esperarSecadora() throws InterruptedException {
            System.out.println("Cliente está usando la secadora.");
            Thread.sleep((int) (Math.random() * 300)); // Simula el tiempo de secado
            System.out.println("Cliente ha terminado de usar la secadora.");
        }
        public void quitarSecadora() {
            secadoras.release();
            System.out.println("Cliente ha liberado la secadora.");
        }
        public void salir() {
            System.out.println("Cliente ha salido de la lavandería.");
        }
}
