public class NotificationService {

    private Observer observer;

    public void registerObserver(Observer observer) {
        this.observer = observer;
    }

    public void notifyObserver(String message) {
        observer.update(message);
    }
}
