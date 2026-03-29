public class Main {
    public static void main(String[] args) {
        System.out.println("Java Web Service Initialized...");
        while (true) {
            try {
                Thread.sleep(10000); // Espera un minuto
                System.out.println("Sistem working and online.");
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}