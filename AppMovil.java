public class AppMovil implements Observer {

    @Override
    public void update(String noticia) {
        System.out.println("App - " + noticia);
    }

}