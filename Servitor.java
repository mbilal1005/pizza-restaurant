class Servitor implements Runnable{
    private Bord bord;

    public Servitor(Bord b) {this.bord = b;}


    public void run(){


        try {
            for (int i = 0; i<10;i++){
                bord.hentPizza();
                Thread.sleep(700);
            }

        } catch (InterruptedException e){}
        
    }
}