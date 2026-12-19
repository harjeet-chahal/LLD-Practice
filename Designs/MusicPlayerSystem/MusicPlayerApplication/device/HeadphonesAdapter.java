package Designs.MusicPlayerSystem.MusicPlayerApplication.device;

import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Song;
import Designs.MusicPlayerSystem.MusicPlayerApplication.external.HeadphonesAPI;

public class HeadphonesAdapter implements IAudioOutputDevice{
    private HeadphonesAPI headphonesApi;

    public HeadphonesAdapter(HeadphonesAPI api){
        this.headphonesApi = api;
    }

    @Override 
    public void playAudio(Song song){
        String payload = song.getTitle() + " by " + song.getTitle();
        headphonesApi.playSoundViaJack(payload);
    }
}
