public class CanalTV implements Observer {

    @Override
    public void update(String noticia) {
        System.out.println("TV - " + noticia);
    }

}