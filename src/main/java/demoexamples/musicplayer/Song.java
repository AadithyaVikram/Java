package demoexamples.musicplayer;

import java.time.LocalDateTime;
import java.util.Date;

public class Song {
    String name;
    String genre;
    LocalDateTime duration;
    Date releaseDate;

    public Song(String name, String genre, LocalDateTime duration, Date releaseDate) {
        this.name = name;
        this.genre = genre;
        this.duration = duration;
        this.releaseDate = releaseDate;
    }

    @Override
    public String toString() {
        return "Song{" +
                "name='" + name + '\'' +
                ", genre='" + genre + '\'' +
                ", duration=" + duration +
                ", releaseDate=" + releaseDate +
                '}';
    }
}
