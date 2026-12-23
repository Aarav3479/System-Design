package manager;

import models.PlayList;
import models.Song;

import java.util.HashMap;
import java.util.Map;

public class PlaylistManager {

    private Map<String, PlayList> playlists = new HashMap<>();
    private static volatile PlaylistManager instance = null;

    private PlaylistManager(){};

    public static PlaylistManager getInstance(){
        if(instance == null){
            synchronized (PlaylistManager.class){
                if(instance == null){
                    instance = new PlaylistManager();
                }
            }
        }
        return instance;
    }

    public void createPlaylist(String playlistName){
        if(playlists.containsKey(playlistName)){
            System.out.println("Playlist already exists");
            return;
        }
        playlists.put(playlistName, new PlayList(playlistName));
    }

    public void addSongToPlaylist(Song song, String playlistName){
        if(!playlists.containsKey(playlistName)){
            throw new RuntimeException("Playlist doesn't exists");
        }
        playlists.get(playlistName).addSong(song);
    }

    public PlayList getPlaylist(String playlistName){
        PlayList returnObject = playlists.get(playlistName);
        if(returnObject == null){
            throw new RuntimeException("Playlist doesn't exist");
        }
        return returnObject;
    }
}
