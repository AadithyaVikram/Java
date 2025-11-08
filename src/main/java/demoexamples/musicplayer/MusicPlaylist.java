package demoexamples.musicplayer;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class MusicPlaylist {

    List<Playlist> playlists=new ArrayList<>();

    public MusicPlaylist() {
    }

    public List<Playlist> getAllPlaylist(){
        return playlists;
    }

    public Playlist getPlaylist(String  givenName){
        return ((Playlist) playlists.stream().filter(playlist -> playlist.name == givenName).findFirst().orElse(null));
    }
    public void addPlaylist(Playlist playlist){
        playlists.add(playlist);
    }
    public void deletePlaylist(String givenName){
        ListIterator listIterator=playlists.listIterator();
        while (listIterator.hasNext()){
            Playlist playlist= (Playlist) listIterator.next();
            if (playlist.name.equals(givenName)){
                playlists.remove(playlist);
                break;
            }
            System.out.println(playlist.name+" "+givenName);

        }
    }
}
