package models;

import java.util.ArrayList;
import java.util.List;

public class PlayList {

    private String playlistName;
    private List<Song> songs;

    public PlayList(String playlistName){
        this.playlistName = playlistName;
        songs = new ArrayList<>();
    }

    public List<Song> getSongs() {
        return songs;
    }

    public void addSong(Song song){
        songs.add(song);
    }

    public String getPlaylistName() {
        return playlistName;
    }
}
