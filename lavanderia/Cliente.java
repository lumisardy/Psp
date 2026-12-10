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
            lavanderia.solicitarCodigo(id);
            lavanderia.esperarCodigo();
            lavanderia.buscarCesta();       // coge la cesta
            lavanderia.quitarLavadora();    // libera la lavadora
            lavanderia.buscarSecadora();
            lavanderia.dejarCesta();        // libera la cesta YA
            
            lavanderia.quitarSecadora();  
            lavanderia.dejarCesta();
            lavanderia.salir();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

}
