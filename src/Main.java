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
