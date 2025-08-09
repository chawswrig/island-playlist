import java.util.Arrays;
import java.util.ArrayList;

public class Playlist {
  public static void main(String[] args) {
    String[] songList = new String[5];
    songList[0] = "Daft Punk - One More Time";
    songList[1] = "Daft Punk - Aerodynamic";
    songList[2] = "Daft Punk - Digital Love";
    songList[3] = "Daft Punk - Harder, Better, Faster, Stronger";
    songList[4] = "Nanowar of Steel - HelloWorld.java";

    ArrayList<String> playlist = new ArrayList<String>();
    
    for(String song : songList) {
      playlist.add(song);
    }

    playlist.remove("Nanowar of Steel - HelloWorld.java");
    System.out.println(playlist);
  }
}
