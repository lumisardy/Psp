package lavanderia;

public class empleado extends Thread {
    private int nClientes;
    private lavanderia lavanderia;

    public empleado(int nClientes, lavanderia lavanderia) {
        this.nClientes = nClientes;
        this.lavanderia = lavanderia;
    }


    @Override
    public void run(){


        try{

            for(int i = 0; i < nClientes; i++){
                
                
                lavanderia.esperarSolicitud();
                Thread.sleep((int)(Math.random()*100));
                lavanderia.generarCodigo();


            }




        }catch (InterruptedException e){
            e.printStackTrace();
        }

    }
}
