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
