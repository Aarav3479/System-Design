package strategy;

import models.PlayList;
import models.Song;

public interface PlaylistStrategy {
    void setPlaylist(PlayList playlist);
    boolean hasNext();
    Song next();
    boolean hasPrevious();
    Song previous();
}
