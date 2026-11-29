public class Reportero {

    private String nombre;
    private CentralNoticias central;

    public Reportero(String nombre, CentralNoticias central) {
        this.nombre = nombre;
        this.central = central;
    }

    public void enviarNoticia(String noticia) {

        System.out.println(
                "\nEsperando noticia: "
                        + nombre
                        + " - "
                        + noticia);

        central.publicarNoticia(noticia);
    }
}
