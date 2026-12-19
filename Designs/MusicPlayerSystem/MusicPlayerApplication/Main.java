package Designs.MusicPlayerSystem.MusicPlayerApplication;

import Designs.MusicPlayerSystem.MusicPlayerApplication.enums.DeviceType;
import Designs.MusicPlayerSystem.MusicPlayerApplication.enums.PlayStrategyType;

public class Main {
    public static void main(String[] args){
        try{
            MusicPlayerApplication application = MusicPlayerApplication.getInstance();

            // Populate history
            application.createSongInLibrary("Kesariya", "Arijit Singh", "/music/kesariya.mp3");
            application.createSongInLibrary("Chaiyya Chaiyya", "Sukhwinder Singh", "/music/chaiyya_chaiyya.mp3");
            application.createSongInLibrary("Tum hi ho", "Arijit Singh", "/music/Tum_hi_ho.mp3");
            application.createSongInLibrary("Jai ho", "A. R. Rahman", "/music/jai_ho.mp3");
            application.createSongInLibrary("Zinda", "Siddharth Mahadevan", "/music/zinda.mp3");

            // create playlist and add songs
            application.createPlaylist("Bollywood Vibes");
            application.addSongToPlaylist("Bollywood Vibes", "Kesariya");
            application.addSongToPlaylist("Bollywood Vibes", "Chaiyya Chaiyya");
            application.addSongToPlaylist("Bollywood Vibes", "Tum hi ho");
            application.addSongToPlaylist("Bollywood Vibes", "Jai ho");

            //Connect Device
            application.connectAudioDevice(DeviceType.BLUETOOTH);

            // play/pause a single song

            application.playSingleSong("Zinda");
            application.pauseCurrentSong("Zinda");
            application.playSingleSong("Zinda");

            System.out.println("\n -- Sequential Playback --\n");
            application.selectPlayStrategy(PlayStrategyType.SEQUENTIAL);
            application.loadPlaylist("Bollywood Vibes");
            application.playAllTracksInPlaylist();

            System.out.println("\n -- Random Playback --\n");
            application.selectPlayStrategy(PlayStrategyType.RANDOM);
            application.loadPlaylist("Bollywood Vibes");
            application.playAllTracksInPlaylist();

            System.out.println("\n -- Custom Queue Playback --\n");
            application.selectPlayStrategy(PlayStrategyType.CUSTOM_QUEUE);
            application.loadPlaylist("Bollywood Vibes");
            application.queueSongNext("Kesariya");
            application.queueSongNext("Tum hi ho");;
            application.playAllTracksInPlaylist();

            System.out.println("\n -- Play Previous in Sequential --\n");
            application.selectPlayStrategy(PlayStrategyType.SEQUENTIAL);
            application.loadPlaylist("Bollywood Vibes");
            application.playAllTracksInPlaylist();

            application.playPreviousTrackInPlaylist();
            application.playPreviousTrackInPlaylist();
        }
        catch(Exception error){
            System.err.println("Error: " + error.getMessage());
        }
    }
}
