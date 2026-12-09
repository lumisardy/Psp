package biblioteca;

public class Main {
    public static void main(String[] args) {
        
        final int MAX_CLIENTES = 12;

        lector[] lectores = new lector[MAX_CLIENTES ];
        biblioteca biblioteca = new biblioteca();
        bibliotecario bibliotecario = new bibliotecario(biblioteca, MAX_CLIENTES);
        bibliotecario.start();


        for (int i = 0; i < MAX_CLIENTES; i++) {
            lectores[i] = new lector(i +1, biblioteca);
            lectores[i].start();
            try {
                Thread.sleep((int) (Math.random() * 80)); // Wait for 1 second before starting the next reader
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            
        }


        for (int i = 0; i < MAX_CLIENTES; i++) {
            try {
                lectores[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        try {
            bibliotecario.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
