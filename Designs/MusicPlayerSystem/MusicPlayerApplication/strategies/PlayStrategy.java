package Designs.MusicPlayerSystem.MusicPlayerApplication.strategies;

import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Playlist;
import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Song;

public interface PlayStrategy {
    void setPlaylist(Playlist playlist);
    Song next();
    boolean hasNext();
    Song previous();
    boolean hasPrevious();
    default void addToNext(Song song){}
}
