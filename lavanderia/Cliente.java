package lavanderia;

public class Cliente extends Thread {

    private int id;
    private lavanderia lavanderia;

    public Cliente(int id, lavanderia lavanderia) {
        this.id = id;
        this.lavanderia = lavanderia;
    }

    @Override
    public void run() {

        try {
            lavanderia.llegar();
            lavanderia.buscarLavadora();
            lavanderia.esperarLavadora();
            lavanderia.quitarLavadora();

            lavanderia.buscarCesta();
            lavanderia.buscarSecadora();
            lavanderia.esperarSecadora();
            lavanderia.quitarSecadora();
            lavanderia.dejarCesta();
            lavanderia.salir();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
