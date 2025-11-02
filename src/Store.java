import java.util.ArrayList;
import java.util.Arrays;

public class Store {
    private ArrayList<User> user;
    private ArrayList<Media>  media;


    public ArrayList<User> getUser() {

        return user;
    }

    public void setUser(ArrayList<User> user) {
       this.user=user;
    }

    public ArrayList<Media> getMedia() {

        return media;
    }

    public void setMedia(ArrayList<Media> media) {
        this.media = media;
    }


    public void addUser(ArrayList<User> user) {

        if(this.user == null){
            this.user = new ArrayList<>();
        }
        this.user.addAll(user);

    }

    public ArrayList<User> DisplayUser() {
        return user;
    }

    public void addMedia(Media media) {

    }

    public ArrayList<Media> DisplayMedia() {
        return media;
    }

    public String SearchBybook(String title) {
        return title;
    }

    @Override
    public String toString() {
        return "Store{" +
                "user=" + user +
                ", media=" + media +
                '}';
    }
}


