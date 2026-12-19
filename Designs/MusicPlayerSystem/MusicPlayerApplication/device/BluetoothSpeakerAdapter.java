package Designs.MusicPlayerSystem.MusicPlayerApplication.device;

import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Song;
import Designs.MusicPlayerSystem.MusicPlayerApplication.external.BluetoothSpeakerAPI;

public class BluetoothSpeakerAdapter implements IAudioOutputDevice{
    private BluetoothSpeakerAPI bluetoothApi;

    public BluetoothSpeakerAdapter(BluetoothSpeakerAPI api){
        this.bluetoothApi = api;
    }

    @Override 
    public void playAudio(Song song){
        String payload = song.getTitle() + " by " + song.getArtist();
        bluetoothApi.playSoundViaBluetooth(payload);
    }
}