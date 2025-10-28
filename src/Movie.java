import java.util.ArrayList;

public class Movie extends Media {
    private int duration;


    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {


    }

    public ArrayList<Movie> RecommendSimilarMovie(ArrayList<Movie> movieCatalog) {
        if(getAuteur() == movieCatalog.get(0).getAuteur() ) {
            return movieCatalog;
        }
        return null;
    }

    public String getMediaType() {
        if (duration > 120) {
            return "Long Movie";
        } else {
            return " Movie ";
        }
    }

        @Override
        public String toString () {
            return super.toString()+" \n" +
                    "Duration: " + getDuration() + "\n";
        }
    }

