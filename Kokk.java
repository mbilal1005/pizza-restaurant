class Kokk implements Runnable{
    private Bord bord;

    public Kokk(Bord b){
        this.bord = b;
    }

    public void run(){
        try {
            for (int i = 0; i<10; i++){
                bord.settPizza();
                Thread.sleep(500);


            }
        } catch (InterruptedException e) {}
    }

}