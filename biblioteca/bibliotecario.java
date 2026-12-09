package biblioteca;

public class bibliotecario extends Thread {
    
    private biblioteca biblioteca;
    private int nLectores;

    public bibliotecario(biblioteca biblioteca,int nlectores) {
        this.biblioteca = biblioteca;
        this.nLectores = nlectores;
    }

    @Override
    public void run() {
        try{

            for (int i = 0; i < nLectores; i++) {
                biblioteca.archivarFicha();
            }


        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
