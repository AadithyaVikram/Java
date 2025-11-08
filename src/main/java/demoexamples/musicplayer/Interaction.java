package demoexamples.musicplayer;


import java.time.LocalDateTime;
import java.util.Date;

public class Interaction {
    public static void main(String[] args) {


        MusicPlaylist musicPlaylist = new MusicPlaylist();


        musicPlaylist.addPlaylist(new

                Playlist("playlist1"));
        musicPlaylist.addPlaylist(new

                Playlist("playlist2"));
        Song song1 = new Song("what", "action", LocalDateTime.now(), new Date(1 / 10 / 20));
        Song song2 = new Song("good", "suspence", LocalDateTime.now(), new Date(2000, 3, 10));
        musicPlaylist.getPlaylist("playlist1").

                addSong(song1);
        musicPlaylist.getPlaylist("playlist1").

                addSong(song2);
//        musicPlaylist.getAllPlaylist().forEach(System.out::println);
//        musicPlaylist.getPlaylist("playlist1").deleteSong(song1);
//        musicPlaylist.getAllPlaylist().forEach(System.out::println);
        musicPlaylist.deletePlaylist("playlist2");
        musicPlaylist.getAllPlaylist().

                forEach(System.out::println);
        System.out.println(musicPlaylist.getPlaylist("playlist1").

                sortByGenre("action", "suspence"));

    }
}
