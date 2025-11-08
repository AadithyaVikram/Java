package demoexamples.musicplayer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Playlist {
    String name;

    public Playlist(String name) {
        this.name = name;
    }

    List<Song> songs=new ArrayList<>();

    List<Song> getAllsongs(){
        return songs;
    }

    void addSong(Song song){
        songs.add(song);
    }
    void deleteSong(Song song){
        songs.remove(song);
    }
    List<Song> sortByGenre(String... givenGenre){
        System.out.println(songs.stream().filter(song -> Arrays.stream(givenGenre).anyMatch(x->x.equals(song.genre))).toList());
        return songs.stream().filter(song -> Arrays.stream(givenGenre).anyMatch(x->x.equals(song.genre))).toList();
    }

    @Override
    public String toString() {
        return "Playlist{" +
                "name='" + name + '\'' +
                ", songs=" + songs +
                '}';
    }
}
