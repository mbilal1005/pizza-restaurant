public class Main{
    public static void main(String[] args){
        Bord bord = new Bord();

        Thread kokk = new Thread(new Kokk(bord));
        Thread servitor = new Thread(new Servitor(bord));


        kokk.start();
        servitor.start();
    }
}