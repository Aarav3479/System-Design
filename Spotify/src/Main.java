import enums.DeviceType;
import enums.StrategyType;

class Main{
    public static void main(String[] args){

        MusicPlayerApplication musicPlayerApplication = MusicPlayerApplication.getInstance();

        musicPlayerApplication.createSong("Hindi song 1", "Hindi Artist 1");
        musicPlayerApplication.createSong("Hindi song 2", "Hindi Artist 2");
        musicPlayerApplication.createSong("Hindi song 3", "Hindi Artist 3");
        musicPlayerApplication.createSong("Hindi song 4", "Hindi Artist 4");

        musicPlayerApplication.createSong("English song 1", "English Artist 1");
        musicPlayerApplication.createSong("English song 2", "English Artist 2");
        musicPlayerApplication.createSong("English song 3", "English Artist 3");
        musicPlayerApplication.createSong("English song 4", "English Artist 4");

        musicPlayerApplication.createPlaylist("Hindi Playlist");
        musicPlayerApplication.createPlaylist("English Playlist");

        musicPlayerApplication.addSongToPlaylist("Hindi song 1", "Hindi Playlist");
        musicPlayerApplication.addSongToPlaylist("Hindi song 2", "Hindi Playlist");
        musicPlayerApplication.addSongToPlaylist("Hindi song 3", "Hindi Playlist");
        musicPlayerApplication.addSongToPlaylist("Hindi song 4", "Hindi Playlist");

        musicPlayerApplication.addSongToPlaylist("English song 1", "English Playlist");
        musicPlayerApplication.addSongToPlaylist("English song 2", "English Playlist");
        musicPlayerApplication.addSongToPlaylist("English song 3", "English Playlist");
        musicPlayerApplication.addSongToPlaylist("English song 4", "English Playlist");

        musicPlayerApplication.connectDevice(DeviceType.HEADPHONES);
        musicPlayerApplication.setStrategy(StrategyType.RANDOM);
        musicPlayerApplication.playSong("Hindi song 1");
        musicPlayerApplication.pauseSong();

        musicPlayerApplication.connectDevice(DeviceType.HEADPHONES);
        musicPlayerApplication.setStrategy(StrategyType.RANDOM);
        musicPlayerApplication.loadPlaylist("English Playlist");
        musicPlayerApplication.playAllSongsInPlaylist();

        musicPlayerApplication.connectDevice(DeviceType.BLUETOOTH);
        musicPlayerApplication.setStrategy(StrategyType.SEQUENTIAL);
        musicPlayerApplication.loadPlaylist("Hindi Playlist");
        musicPlayerApplication.playAllSongsInPlaylist();

        musicPlayerApplication.connectDevice(DeviceType.WIRED);
        musicPlayerApplication.setStrategy(StrategyType.RANDOM);
        musicPlayerApplication.loadPlaylist("Hindi Playlist");
        musicPlayerApplication.playNextSongInPlaylist();
        musicPlayerApplication.playNextSongInPlaylist();
        musicPlayerApplication.playNextSongInPlaylist();
        musicPlayerApplication.playPreviousSongInPlaylist();
        musicPlayerApplication.playPreviousSongInPlaylist();
    }
}