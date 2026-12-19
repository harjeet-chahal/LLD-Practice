package Designs.MusicPlayerSystem.MusicPlayerApplication;

import Designs.MusicPlayerSystem.MusicPlayerApplication.core.AudioEngine;
import Designs.MusicPlayerSystem.MusicPlayerApplication.device.IAudioOutputDevice;
import Designs.MusicPlayerSystem.MusicPlayerApplication.managers.DeviceManager;
import Designs.MusicPlayerSystem.MusicPlayerApplication.managers.PlaylistManager;
import Designs.MusicPlayerSystem.MusicPlayerApplication.managers.StrategyManager;
import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Playlist;
import Designs.MusicPlayerSystem.MusicPlayerApplication.models.Song;
import Designs.MusicPlayerSystem.MusicPlayerApplication.strategies.PlayStrategy;
import Designs.MusicPlayerSystem.MusicPlayerApplication.enums.*;


public class MusicPlayerFacade{
    private static MusicPlayerFacade instance = null;
    private AudioEngine audioEngine;
    private Playlist loadedPlaylist;
    private PlayStrategy playStrategy;

    private MusicPlayerFacade(){
        loadedPlaylist = null;
        playStrategy = null;
        audioEngine = new AudioEngine();
    }

    public static synchronized MusicPlayerFacade getInstance(){
        if(instance == null){
            instance = new MusicPlayerFacade();
        }
        return instance;
    }

    public void connectDevice(DeviceType deviceType){
        DeviceManager.getInstance().connect(deviceType);
    }

    public void setPlayStrategy(PlayStrategyType strategyType){
        playStrategy = StrategyManager.getInstance().getStrategy(strategyType);
    }

    public void loadPlaylist(String name){
        loadedPlaylist = PlaylistManager.getInstance().getPlaylist(name);
        if(playStrategy == null){
            throw new RuntimeException("Play strategy not set before loading.");
        }
        playStrategy.setPlaylist(loadedPlaylist);
    }

    public void playSong(Song song){
        if(!DeviceManager.getInstance().hasOutputDevice()){
            throw new RuntimeException("No audio device connected.");
        }
        IAudioOutputDevice device = DeviceManager.getInstance().getOutputDevice();
        audioEngine.play(device, song);
    }

    public void pauseSong(Song song){
        if(!audioEngine.getCurrentSongTitle().equals(song.getTitle())){
            throw new RuntimeException("Cannot pause \"" + song.getTitle() + "\"; not currently playing.");
        }
        audioEngine.pause();
    }

    public void playAllTracks(){
        if(loadedPlaylist == null){
            throw new RuntimeException("No playlist loaded.");
        }
        while(playStrategy.hasNext()){
            Song nextSong = playStrategy.next();
            IAudioOutputDevice device = DeviceManager.getInstance().getOutputDevice();
            audioEngine.play(device, nextSong);
        }
        System.out.println("Completed playlist: " + loadedPlaylist.getPlaylistName());
    }

    public void playNextTrack(){
        if(loadedPlaylist == null){
            throw new RuntimeException("No playlist loaded.");
        }
        if(playStrategy.hasNext()){
            Song nextSong = playStrategy.next();
            IAudioOutputDevice device = DeviceManager.getInstance().getOutputDevice();
            audioEngine.play(device, nextSong);
        }
        else{
            System.out.println("Completed Playlist: " + loadedPlaylist.getPlaylistName());
        }
    }

    public void playPreviousTrack(){
        if(loadedPlaylist == null){
            throw new RuntimeException("No playlist loaded.");
        }
        if(playStrategy.hasPrevious()){
            Song prevSong = playStrategy.previous();
            IAudioOutputDevice device = DeviceManager.getInstance().getOutputDevice();
            audioEngine.play(device, prevSong);
        }
        else{
            System.out.println("Completed playlist: " + loadedPlaylist.getPlaylistName());
        }
    }

    public void enqueueNext(Song song){
        playStrategy.addToNext(song);
    }
}