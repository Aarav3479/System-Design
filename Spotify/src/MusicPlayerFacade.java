import core.AudioEngine;
import enums.DeviceType;
import enums.StrategyType;
import manager.DeviceManager;
import manager.PlaylistManager;
import manager.StrategyManager;
import models.PlayList;
import models.Song;
import strategy.PlaylistStrategy;

public class MusicPlayerFacade {

    private PlayList currPlaylist;
    private PlaylistStrategy strategy;
    private static AudioEngine audioEngine;
    private static DeviceManager deviceManager;
    private static StrategyManager strategyManager;
    private static PlaylistManager playlistManager;
    private static volatile MusicPlayerFacade instance = null;

    private MusicPlayerFacade(){};

    public static MusicPlayerFacade getInstance(){
        if(instance == null){
            synchronized (MusicPlayerFacade.class){
                if(instance == null){
                    instance = new MusicPlayerFacade();
                    audioEngine = new AudioEngine();
                    deviceManager = DeviceManager.getInstance();
                    strategyManager = StrategyManager.getInstance();
                    playlistManager = PlaylistManager.getInstance();
                }
            }
        }
        return instance;
    }

    public void connectDevice(DeviceType deviceType){
        deviceManager.connect(deviceType);
    }

    public void setStrategy(StrategyType strategyType) {
        this.strategy = strategyManager.getStrategy(strategyType);
    }

    public void playSong(Song song){
        if(!deviceManager.hasOutputDevice()){
            System.out.println("No device connected");
            return;
        }
        audioEngine.play(song, deviceManager.getOutputDevice());
    }

    public void pauseSong(){
        audioEngine.pause();
    }

    void loadPlaylist(String playlistName){
        this.currPlaylist = playlistManager.getPlaylist(playlistName);
        if(strategy == null){
            throw new RuntimeException("Play Strategy not set before loading playlist");
        }
        strategy.setPlaylist(currPlaylist);
    }

    void playAllTracks(){
        if(currPlaylist == null){
            throw new RuntimeException("Playlist not set before playing");
        }
        while(strategy.hasNext()){
            Song song = strategy.next();
            playSong(song);
        }
        System.out.println("Completed Playlist " + currPlaylist.getPlaylistName());
    }

    void playNextTrack(){
        if(currPlaylist == null){
            throw new RuntimeException("Playlist not set before playing");
        }
        if(strategy.hasNext()){
            Song song = strategy.next();
            playSong(song);
        }
        else{
            System.out.println("Next song cannot be played");
        }
    }

    void playPreviousTrack(){
        if(currPlaylist == null){
            throw new RuntimeException("Playlist not set before playing");
        }
        if(strategy.hasPrevious()){
            Song song = strategy.previous();
            playSong(song);
        }
        else{
            System.out.println("Previous song cannot be played");
        }
    }

    public void createPlaylist(String playlistName){
        playlistManager.createPlaylist(playlistName);
    }

    public void getPlaylist(String playlistName){
        playlistManager.getPlaylist(playlistName);
    }

    public void addSongToPlaylist(Song song, String playlistName){
        playlistManager.addSongToPlaylist(song, playlistName);
    }
}
