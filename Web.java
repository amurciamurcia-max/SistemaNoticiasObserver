public class Web implements Observer {

    @Override
    public void update(String noticia) {
        System.out.println("Web - " + noticia);
    }

}