package biblioteca;



public class lector extends Thread {
    
    private int id;
    private biblioteca biblioteca;

    public lector(int id, biblioteca biblioteca) {
        this.id = id;
        this.biblioteca = biblioteca;
    }

    @Override
    public void run() {
        biblioteca.entrar(id);
        biblioteca.buscarpuesto();
        biblioteca.leer(id); 
        biblioteca.salir(id);
    }

}
