package lavanderia;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        final int NUM_CLIENTES = 15;
        lavanderia lavanderia = new lavanderia();
        empleado empleado = new empleado(NUM_CLIENTES,lavanderia);
        Cliente[] clientes = new Cliente[NUM_CLIENTES];

        empleado.start();
        for(int i = 0; i < NUM_CLIENTES; i++){

            clientes[i] = new Cliente(i+1,lavanderia);
            clientes[i].start();
        }


        for(Cliente cliente : clientes){

            try {
                cliente.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }


        }

        
        empleado.join();
        

    }
}
