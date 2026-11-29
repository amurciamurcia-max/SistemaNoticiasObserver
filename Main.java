public class Main {

    public static void main(String[] args) {

        CentralNoticias central = new CentralNoticias();

        Observer web = new Web();
        Observer tv = new CanalTV();
        Observer app = new AppMovil();

        central.addObserver(web);
        central.addObserver(tv);
        central.addObserver(app);

        Reportero reportero1 =
                new Reportero("Reportero 1", central);

        Reportero reportero2 =
                new Reportero("Reportero 2", central);

        Reportero reportero3 =
                new Reportero("Reportero 3", central);

        Reportero reportero4 =
                new Reportero("Reportero 4", central);

        reportero1.enviarNoticia(
                "La bolsa ha caído");

        reportero3.enviarNoticia(
                "El Real Madrid de nuevo gana la Champions");

        reportero2.enviarNoticia(
                "Nueva reforma educativa anunciada");

        reportero4.enviarNoticia(
                "Avances tecnológicos impulsan la IA");
    }
}