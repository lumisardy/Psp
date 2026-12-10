package lavanderia;

public class Cesta {
    private boolean disponible;

    public Cesta() {
        this.disponible = true;
    }

    public synchronized void cogerCesta() throws InterruptedException {
        while (!disponible) {
            wait();
        }
        disponible = false;
    }

    public synchronized void dejarCesta() {
        disponible = true;
        notifyAll();
    }
}
