package Designs.MusicPlayerSystem.MusicPlayerApplication.device;

import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Song;
import Designs.MusicPlayerSystem.MusicPlayerApplication.external.WiredSpeakerAPI;

public class WiredSpeakerAdapter implements IAudioOutputDevice {
    private WiredSpeakerAPI wiredApi;

    public WiredSpeakerAdapter(WiredSpeakerAPI api){
        this.wiredApi = api;
    }

    @Override 
    public void playAudio(Song song){
        String payload = song.getTitle() + " by " + song.getArtist();
        wiredApi.playSoundViaCable(payload);
    }
}
