package device;

import external.BluetoothAPI;
import models.Song;

public class BluetoothAdapter implements IAudioOutputDevice{

    BluetoothAPI bluetoothAPI = new BluetoothAPI();
    @Override
    public void playAudio(Song song) {
        bluetoothAPI.playSoundViaBluetooth(song.getSongName() + " by " + song.getArtistName());
    }
}
