package strategy;

import models.PlayList;
import models.Song;
import java.util.List;

public class SequentialStrategy implements PlaylistStrategy {

    private PlayList currPlaylist;
    private int ind;
    List<Song> songs;

    public SequentialStrategy(){
        ind = 0;
    }

    @Override
    public boolean hasNext() {
        return ind < songs.size();
    }

    @Override
    public Song next() {
        if(!hasNext()){
            System.out.println("Playlist has finished");
            return null;
        }
        return songs.get(ind++);
    }

    @Override
    public boolean hasPrevious() {
        return ind>0;
    }

    @Override
    public Song previous() {
        if(!hasPrevious()){
            System.out.println("Previous song doesn't exist");
            return null;
        }
        return songs.get(--ind);
    }

    @Override
    public void setPlaylist(PlayList playlist){
        currPlaylist = playlist;
        songs = currPlaylist.getSongs();
    }
}
