import java.util.ArrayList;

public class Music extends Media {
    private String artist;


    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void listen(User user){

    }

    public ArrayList<Music> generalPlaylist( ArrayList<Music> musicCatalog){
        return musicCatalog;
    }

    public String getMediaType() {
        if(getPrice() >= 10) {
            return "Premium Music";
        }
        return "Music";
    }

    @Override
    public String toString() {
        return  super.toString()+ "\n" +
                "Artist: " + getArtist() + "\n";
    }
}