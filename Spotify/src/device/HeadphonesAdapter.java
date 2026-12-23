package device;

import external.HeadphonesAPI;
import models.Song;

public class HeadphonesAdapter implements IAudioOutputDevice{

    HeadphonesAPI headphonesAPI = new HeadphonesAPI();
    @Override
    public void playAudio(Song song) {
        headphonesAPI.playSoundViaHeadphones(song.getSongName() + " by " + song.getArtistName());
    }
}
