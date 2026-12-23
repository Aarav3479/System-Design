import enums.DeviceType;
import enums.StrategyType;
import models.Song;

import java.util.HashMap;
import java.util.Map;

public class MusicPlayerApplication {

    private static volatile MusicPlayerApplication instance = null;
    private static Map<String, Song> songs;
    private static MusicPlayerFacade musicPlayerFacade;

    private MusicPlayerApplication(){}

    public static MusicPlayerApplication getInstance(){
        if(instance == null){
            synchronized (MusicPlayerApplication.class){
                if(instance == null){
                    instance = new MusicPlayerApplication();
                    songs = new HashMap<>();
                    musicPlayerFacade = MusicPlayerFacade.getInstance();
                }
            }
        }
        return instance;
    }

    public void createSong(String songName, String artistName){
        Song song = new Song(songName,artistName);
        songs.put(songName, song);
    }

    public void createPlaylist(String playlistName){
        musicPlayerFacade.createPlaylist(playlistName);
    }

    public void addSongToPlaylist(String songName, String playlistName){
        Song song = songs.get(songName);
        if(song == null){
            System.out.println("Song doesn't exist");
        }
        musicPlayerFacade.addSongToPlaylist(song, playlistName);
    }

    public void connectDevice(DeviceType deviceType){
        musicPlayerFacade.connectDevice(deviceType);
    }

    public void setStrategy(StrategyType strategyType){
        musicPlayerFacade.setStrategy(strategyType);
    }

    public void loadPlaylist(String playlistName){
        musicPlayerFacade.loadPlaylist(playlistName);
    }

    public void playSong(String songName){
        Song song = songs.get(songName);
        if(song == null){
            System.out.println("Song doesn't exist");
        }
        musicPlayerFacade.playSong(song);
    }

    public void pauseSong(){
        musicPlayerFacade.pauseSong();
    }

    public void playAllSongsInPlaylist(){
        musicPlayerFacade.playAllTracks();
    }

    public void playNextSongInPlaylist(){
        musicPlayerFacade.playNextTrack();
    }

    public void playPreviousSongInPlaylist(){
        musicPlayerFacade.playPreviousTrack();
    }
}
