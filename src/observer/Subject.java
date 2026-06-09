package observer;

public interface Subject {
    void suscribir(Observer observer);
    void desuscribir(Observer observer);
    void notificarObservers();
}
