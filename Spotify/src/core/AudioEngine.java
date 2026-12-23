package core;

import device.IAudioOutputDevice;
import models.Song;

public class AudioEngine {

    private boolean isSongPaused;
    private Song currSong;

    public AudioEngine(){
        isSongPaused = false;
        currSong = null;
    }

    public void play(Song song, IAudioOutputDevice audioOutputDevice){
        if(song == null){
            throw new RuntimeException("No song specified");
        }
        if(isPaused() && currSong == song){
            isSongPaused = false;
            System.out.println("Resuming the song " + currSong.getSongName());
        }
        else {
            currSong = song;
            isSongPaused = false;
            System.out.println("Playing the song " + currSong.getSongName());
        }
        audioOutputDevice.playAudio(song);
    }

    public void pause(){
        if (currSong == null) {
            throw new RuntimeException("No song is currently playing to pause.");
        }
        if (isSongPaused) {
            throw new RuntimeException("Song is already paused.");
        }
        isSongPaused = true;
        System.out.println("Pausing song: " + currSong.getSongName());
    }

    public boolean isPaused(){
        return isSongPaused;
    }
}
