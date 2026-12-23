package device;

import external.WiredAPI;
import models.Song;

public class WiredAdapter implements IAudioOutputDevice{

    WiredAPI wiredAPI = new WiredAPI();
    @Override
    public void playAudio(Song song) {
        wiredAPI.playSoundViaWired(song.getSongName() + " by " + song.getArtistName());
    }
}
