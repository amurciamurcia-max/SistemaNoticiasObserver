import java.util.ArrayList;
import java.util.List;

public class CentralNoticias implements Subject {

    private List<Observer> observadores;
    private String noticiaActual;

    public CentralNoticias() {
        observadores = new ArrayList<>();
    }

    @Override
    public void addObserver(Observer observer) {
        observadores.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        observadores.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observadores) {
            observer.update(noticiaActual);
        }
    }

    public void publicarNoticia(String noticia) {
        this.noticiaActual = noticia;

        System.out.println("\nNueva noticia publicada:");
        System.out.println(noticia);

        notifyObservers();
    }
}