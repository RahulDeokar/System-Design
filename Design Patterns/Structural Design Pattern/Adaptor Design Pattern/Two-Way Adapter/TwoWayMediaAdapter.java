class TwoWayMediaAdapter implements AudioPlayer, VideoPlayer {
    private MP3Player mp3Player;
    private MP4Player mp4Player;

    public TwoWayMediaAdapter(MP3Player mp3, MP4Player mp4) {
        this.mp3Player = mp3;
        this.mp4Player = mp4;
    }

    // Adapts VideoPlayer to AudioPlayer
    public void playAudio() {
        mp3Player.playAudio(); 
    }

    // Adapts AudioPlayer to VideoPlayer
    public void playVideo() {
        mp4Player.playVideo();
    }
}
