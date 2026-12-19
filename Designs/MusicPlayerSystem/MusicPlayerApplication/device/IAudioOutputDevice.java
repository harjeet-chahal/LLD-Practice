package Designs.MusicPlayerSystem.MusicPlayerApplication.device;

import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Song;

public interface IAudioOutputDevice{
    void playAudio(Song song);
}