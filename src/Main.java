import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {


        Media media1 = new Media();
        media1.setAuteur("Ahmed");
        media1.setTitle("Qodrat");
        media1.setPrice(25);
        media1.setISBN("123456781234");
        System.out.println("Media Info:");
        System.out.println(media1.toString());
        System.out.println("-----------------------------------");

        ArrayList <Review> rv = new ArrayList<>();

        Review review1 = new Review();
        review1.setComment("Excellent ");
        review1.setRating(6);
        review1.setUsername("Ibrahim");
        System.out.println("Review Info:");
        System.out.println(review1.toString());
        System.out.println("-----------------------------------");


        Book book1 = new Book();
        book1.setTitle("Rivals Book");
        book1.setAuteur("Abdulatif");
        book1.setStock(10);
        book1.setISBN("123322122");
        book1.setPrice(200);
        book1.addReview(review1);
        System.out.println("Book Info:");
        System.out.println(book1.toString());
        System.out.println("-----------------------------------");


        Music music1 = new Music();
        music1.setAuteur("Ahmed");
        music1.setArtist("Abdo");
        music1.setTitle("Forever");
        music1.setPrice(100);
        music1.setISBN("999919");
        System.out.println("Music Info:");
        System.out.println(music1.toString());
        System.out.println("-----------------------------------");


        User user1 = new User();
        user1.setUsername("abosaad");
        user1.setEmail("ibra99@gmail.com");
        ArrayList<Media> userMediaList = new ArrayList<>();
        userMediaList.add(media1);
        user1.setShoppingCart(userMediaList);
        user1.setPurcahseMedialist(userMediaList);
        System.out.println("User Info:");
        System.out.println(user1.toString());
        System.out.println("-----------------------------------");


        Movie movie1 = new Movie();
        movie1.setTitle("Horror 1");
        movie1.setAuteur("Ahmed");
        movie1.setISBN("12882821");
        movie1.setPrice(200);
        movie1.setDuration(140);

        ArrayList<Movie> movieCatalog = new ArrayList<>();
        movieCatalog.add(movie1);

        ArrayList<Movie> recomnded = movie1.RecommendSimilarMovie(movieCatalog);

        System.out.println("Movie Info:");
        System.out.println(movie1.toString());
        if (!recomnded.isEmpty()) {
            System.out.println(" recomnded movies found: " + recomnded.size());
        } else {
            System.out.println("No smilar");
        }
        System.out.println("-----------------------------------");


        Store store1 = new Store();

        System.out.println("Store Info:");
        System.out.println(store1.toString());
        System.out.println("-----------------------------------");
    }
}
