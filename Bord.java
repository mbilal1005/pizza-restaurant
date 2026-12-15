
class Bord{
    private int pizzaer = 0;
    private final int MAX = 5;

    public synchronized void settPizza() throws InterruptedException {
        while (pizzaer >= MAX){
            wait();
        }
        pizzaer++;
        System.out.println("kokk: la på en pizza  ('" + pizzaer + "' på bordet)");
        notifyAll();
    }

    public synchronized void hentPizza() throws InterruptedException{
        while (pizzaer == 0){
            wait();
        }
        pizzaer--;
        System.out.println("Servitør: hentet en pizza  ('" + pizzaer + "' på bordet)");
        notifyAll();
    }

}