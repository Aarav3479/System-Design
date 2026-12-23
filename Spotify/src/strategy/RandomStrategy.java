package strategy;

import models.PlayList;
import models.Song;

import java.util.*;

public class RandomStrategy implements PlaylistStrategy{

    PlayList currPlaylist;
    Deque<Song> previousSongs;
    List<Song> songs;

    public RandomStrategy(){
        previousSongs = new ArrayDeque<>();
    }

    @Override
    public boolean hasNext() {
        return !songs.isEmpty();
    }

    @Override
    public Song next() {
        if(!hasNext()){
            System.out.println("Playlist is finished, next song not available");
            return null;
        }
        Random random = new Random();
        int randInd = random.nextInt(songs.size());
        Song returnSong = songs.get(randInd);
        Collections.swap(songs, randInd, songs.size()-1);
        songs.removeLast();
        previousSongs.push(returnSong);
        return returnSong;
    }

    @Override
    public boolean hasPrevious() {
        return !previousSongs.isEmpty();
    }

    @Override
    public Song previous() {
        if(!hasPrevious()){
            System.out.println("Previous song doesn't exist");
            return null;
        }
        return previousSongs.pop();
    }

    @Override
    public void setPlaylist(PlayList playlist){
        currPlaylist = playlist;
        songs = currPlaylist.getSongs();
    }
}
