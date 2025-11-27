public class Main {
    public static void main(String[] args) {
        MP3Player mp3 = new MP3Player();
        MP4Player mp4 = new MP4Player();

        TwoWayMediaAdapter adapter = new TwoWayMediaAdapter(mp3, mp4);

        System.out.println("Using as AudioPlayer:");
        adapter.playAudio();

        System.out.println("Using as VideoPlayer:");
        adapter.playVideo();
    }
}
