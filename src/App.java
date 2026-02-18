public interface MediaPlayer {
    void play(String fileName);
}


public class LegacyPlayer {

    public void playFile(String file) {
        System.out.println("Playing media using legacy player: " + file);
    }
}

public class MediaAdapter implements MediaPlayer {

    private LegacyPlayer legacyPlayer;

    public MediaAdapter(LegacyPlayer legacyPlayer) {
        this.legacyPlayer = legacyPlayer;
    }

    @Override
    public void play(String fileName) {
        legacyPlayer.playFile(fileName);
    }
}

public interface Observer {
    void update(String message);
}

public class User implements Observer {

    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received notification: " + message);
    }
}

public class NotificationService {

    private Observer observer;

    public void registerObserver(Observer observer) {
        this.observer = observer;
    }

    public void notifyObserver(String message) {
        observer.update(message);
    }
}

public class Main {

    public static void main(String[] args) {

        // Singleton usage
        Logger logger = Logger.getInstance();
        logger.log("Application started");

        // Adapter usage
        MediaPlayer player = new MediaAdapter(new LegacyPlayer());
        player.play("sample_song.mp3");

        // Observer usage
        NotificationService service = new NotificationService();
        User user = new User("Alice");

        service.registerObserver(user);
        service.notifyObserver("New media file is available");

        logger.log("Application finished");
    }
}

