import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book();
        Book book2 = new Book();
        Book book3 = new Book();


        AcademicBook AcademicBook1 = new AcademicBook();
        AcademicBook AcademicBook2 = new AcademicBook();
        AcademicBook AcademicBook3 = new AcademicBook();


        Novel novel1 = new Novel();
        Novel novel2 = new Novel();
        Novel novel3 = new Novel();


        Music music1 = new Music();
        Music music2 = new Music();
        Music music3 = new Music();


        Movie movie1 = new Movie();
        Movie movie2 = new Movie();
        Movie movie3 = new Movie();


        User user1 = new User();
        User user2 = new User();
        User user3 = new User();


        Review review1 = new Review();
        Review review2 = new Review();
        Review review3 = new Review();

        review1.setUsername("ibra");
        review1.setRating(4);
        review1.setComment("Very good product, fast delivery");

        review2.setUsername("sultan");
        review2.setRating(3);
        review2.setComment("Average quality, expected better");

        review3.setUsername("abdullah");
        review3.setRating(5);
        review3.setComment("Excellent! Highly recommended");



        book1.setTitle("Clean Code");
      book1.setAuteur("Robert C. Martin");
      book1.setISBN("123456789");
      book1.setPrice(150.00);
      book1.setStock(10);
      book1.addReview(review1);








      book2.setTitle("Head First Java ");
      book2.setAuteur("Kathy Sierra & Bert Bates");
      book2.setISBN("12345678");
      book2.setPrice(120.00);
      book2.setStock(28);
      book2.addReview(review2);

        book3.setTitle("Atomic Habits ");
        book3.setAuteur("James Clear");
        book3.setISBN("1234567");
        book3.setPrice(90.00);

        book3.setStock(12);
        book3.addReview(review3);

        System.out.println(book1.toString());
        System.out.println(book2.toString());
        System.out.println(book3.toString());



        AcademicBook1.setTitle("Introduction to Algorithms");
        AcademicBook1.setAuteur("Thomas H. Cormen");
        AcademicBook1.setISBN("12345");
        AcademicBook1.setPrice(177.00);
        AcademicBook1.setSubject("Algorithms");
        AcademicBook1.setStock(22);
        AcademicBook1.addReview(review1);

        AcademicBook2.setTitle("Discrete Mathematics and Its Applications");
        AcademicBook2.setAuteur("Kenneth Rosen");
        AcademicBook2.setISBN("1234");
        AcademicBook2.setPrice(175.00);
        AcademicBook2.setSubject("Discrete Mathematics");

        AcademicBook2.setStock(28);
        AcademicBook2.addReview(review2);

        AcademicBook3.setTitle("Operating System Concepts");
        AcademicBook3.setAuteur("Silberschatz");
        AcademicBook3.setISBN("123");
        AcademicBook3.setPrice(127.00);
        AcademicBook3.setSubject("Operating System");
        AcademicBook3.setStock(33);
        AcademicBook3.addReview(review3);


        System.out.println(AcademicBook1.toString());
        System.out.println(AcademicBook2.toString());
        System.out.println(AcademicBook3.toString());



        novel1.setTitle("1984");
        novel1.setAuteur("George Orwell");
        novel1.setISBN("987654321");
        novel1.setPrice(88.00);
        novel1.setGenere("Dystopian");

        novel2.setTitle("The Alchemist");
        novel2.setAuteur("Paulo Coelho");
        novel2.setISBN("876543219");
        novel2.setPrice(75.00);
        novel2.setGenere("Adventure / Philosophy");

        novel3.setTitle("To Kill a Mockingbird");
        novel3.setAuteur("Harper Lee");
        novel3.setISBN("765432198");
        novel3.setPrice(95.00);
        novel3.setGenere("Classic / Drama");


        System.out.println(novel1.toString());
        System.out.println(novel2.toString());
        System.out.println(novel3.toString());








        music1.setTitle("Blinding Lights");
        music1.setAuteur("The Weeknd");
        music1.setISBN("111222333");
        music1.setPrice(10.00);
        music1.setArtist("The Weeknd");

        music2.setTitle("Shape of You");
        music2.setAuteur("Ed Sheeran");
        music2.setISBN("444555666");
        music2.setPrice(9.50);
        music2.setArtist("Ed Sheeran");

        music3.setTitle("Believer");
        music3.setAuteur("Imagine Dragons");
        music3.setISBN("777888999");
        music3.setPrice(8.75);
        music3.setArtist("Imagine Dragons");

        System.out.println(music1.toString());
        System.out.println(music2.toString());
        System.out.println(music3.toString());









        movie1.setTitle("Inception");
        movie1.setAuteur("Christopher Nolan");
        movie1.setISBN("111222333");
        movie1.setPrice(40.00);
        movie1.setDuration(148);

        movie2.setTitle("Interstellar");
        movie2.setAuteur("Christopher Nolan");
        movie2.setISBN("444555666");
        movie2.setPrice(45.00);
        movie2.setDuration(169);

        movie3.setTitle("The Matrix");
        movie3.setAuteur("The Wachowski Sisters");
        movie3.setISBN("777888999");
        movie3.setPrice(35.00);
        movie3.setDuration(136);

        System.out.println(movie1.toString());
        System.out.println(movie2.toString());
        System.out.println(movie3.toString());




            Media media1 = new Media();
            media1.setAuteur(book1.getAuteur());
            media1.setISBN(book1.getISBN());
            media1.setTitle(book1.getTitle());
            media1.setPrice(book1.getPrice());

        Media media2 = new Media();
        media2.setAuteur(book2.getAuteur());
        media2.setISBN(book2.getISBN());
        media2.setTitle(book2.getTitle());
        media2.setPrice(book2.getPrice());

        Media media3 = new Media();
        media3.setAuteur(book3.getAuteur());
        media3.setISBN(book3.getISBN());
        media3.setTitle(book3.getTitle());
        media3.setPrice(book3.getPrice());


        Media media4 = new Media();
        media4.setAuteur(AcademicBook1.getAuteur());
        media4.setISBN(AcademicBook1.getISBN());
        media4.setTitle(AcademicBook1.getTitle());
        media4.setPrice(AcademicBook1.getPrice());

        Media media5 = new Media();
        media5.setAuteur(AcademicBook2.getAuteur());
        media5.setISBN(AcademicBook2.getISBN());
        media5.setTitle(AcademicBook2.getTitle());
        media5.setPrice(AcademicBook2.getPrice());

        Media media6 = new Media();
        media6.setAuteur(AcademicBook3.getAuteur());
        media6.setISBN(AcademicBook3.getISBN());
        media6.setTitle(AcademicBook3.getTitle());
        media6.setPrice(AcademicBook3.getPrice());


        Media media7 = new Media();
        media7.setAuteur(novel1.getAuteur());
        media7.setISBN(novel1.getISBN());
        media7.setTitle(novel1.getTitle());
        media7.setPrice(novel1.getPrice());

        Media media8 = new Media();
        media8.setAuteur(novel2.getAuteur());
        media8.setISBN(novel2.getISBN());
        media8.setTitle(novel2.getTitle());
        media8.setPrice(novel2.getPrice());

        Media media9 = new Media();
        media9.setAuteur(novel3.getAuteur());
        media9.setISBN(novel3.getISBN());
        media9.setTitle(novel3.getTitle());
        media9.setPrice(novel3.getPrice());


        Media media10 = new Media();
        media10.setAuteur(music1.getAuteur());
        media10.setISBN(music1.getISBN());
        media10.setTitle(music1.getTitle());
        media10.setPrice(music1.getPrice());

        Media media11 = new Media();
        media11.setAuteur(music2.getAuteur());
        media11.setISBN(music2.getISBN());
        media11.setTitle(music2.getTitle());
        media11.setPrice(music2.getPrice());

        Media media12 = new Media();
        media12.setAuteur(music3.getAuteur());
        media12.setISBN(music3.getISBN());
        media12.setTitle(music3.getTitle());
        media12.setPrice(music3.getPrice());


        Media media13 = new Media();
        media13.setAuteur(movie1.getAuteur());
        media13.setISBN(movie1.getISBN());
        media13.setTitle(movie1.getTitle());
        media13.setPrice(movie1.getPrice());

        Media media14 = new Media();
        media14.setAuteur(movie2.getAuteur());
        media14.setISBN(movie2.getISBN());
        media14.setTitle(movie2.getTitle());
        media14.setPrice(movie2.getPrice());


        Media media15 = new Media();
        media15.setAuteur(movie3.getAuteur());
        media15.setISBN(movie3.getISBN());
        media15.setTitle(movie3.getTitle());
        media15.setPrice(movie3.getPrice());


        ArrayList <Media> mediaArrs = new ArrayList<>();
//        mediaArrs.add(media1);
//        mediaArrs.add(media2);
//        mediaArrs.add(media3);
//        mediaArrs.add(media4);
//        mediaArrs.add(media5);
//        mediaArrs.add(media6);
//        mediaArrs.add(media7);
//        mediaArrs.add(media8);
//        mediaArrs.add(media9);
//        mediaArrs.add(media10);
//        mediaArrs.add(media11);
//        mediaArrs.add(media12);
//        mediaArrs.add(media13);
//        mediaArrs.add(media14);
//        mediaArrs.add(media15);


        //System.out.println(mediaArrs.toString());











        user1.setUsername("ibra");
        user1.setEmail("ibra@gmail.com");
        user1.addToCart(media1);
        user1.addToCart(media2);
        user1.setShoppingCart(mediaArrs);
        user1.setPurcahseMedialist(mediaArrs);
        user1.CheckOut();
        System.out.println(user1.toString());


        user2.setUsername("sultan");
        user2.setEmail("sultan@gmail.com");

        user3.setUsername("abdullah");
        user3.setEmail("abdullah@gmail.com");


        System.out.println(user1.toString());
        System.out.println(user2.toString());
        System.out.println(user3.toString());







        System.out.println(review1.toString());
        System.out.println(review2.toString());
        System.out.println(review3.toString());







        user1.setUsername("ibra");
        user1.setEmail("ibra@gmail.com");
        user1.addToCart(media1);
        user1.addToCart(media2);
        user1.setShoppingCart(mediaArrs);
        user1.setPurcahseMedialist(mediaArrs);

        System.out.println(user1.toString());
        System.out.println(" Check out");
        user1.CheckOut();


    }
}

// ======================= Novel =======================
/*
Novel 1: "1984" by George Orwell - Genre: Dystopian
Novel 2: "The Alchemist" by Paulo Coelho - Genre: Adventure / Philosophy
Novel 3: "To Kill a Mockingbird" by Harper Lee - Genre: Classic / Drama
*/

// ======================= Movie =======================
/*
Movie 1: "Inception" directed by Christopher Nolan - 2010 - Genre: Sci-Fi / Thriller
Movie 2: "Interstellar" directed by Christopher Nolan - 2014 - Genre: Sci-Fi / Drama
Movie 3: "The Matrix" directed by The Wachowski Sisters - 1999 - Genre: Sci-Fi / Action
*/

// ======================= Music =======================
/*
Music 1: "Blinding Lights" by The Weeknd - 2020 - Genre: Pop / Synthwave
Music 2: "Shape of You" by Ed Sheeran - 2017 - Genre: Pop
Music 3: "Believer" by Imagine Dragons - 2017 - Genre: Rock
*/

// ======================= Media =======================
/*
Media 1: "National Geographic: Wild Africa" - Documentary - TV
Media 2: "TEDx Talk: The Power of Habits" - Talk - YouTube
Media 3: "Our Planet" - Nature Series - Netflix
*/

// ======================= User =======================
/*
User 1: Ibrahim - Type: Buyer - Email: ibra@example.com
User 2: Sultan - Type: Seller - Email: sultan@example.com
User 3: Sayel - Type: Admin - Email: sayel@example.com
*/

// ======================= Store =======================
/*
Store 1: "Tech Zone" - Category: Electronics + Books - Location: Riyadh
Store 2: "MediaHub" - Category: Movies + Music - Location: Jeddah
Store 3: "ReadersPoint" - Category: Books Only - Location: Dammam
*/

// ======================= Review =======================
/*
Review 1: ⭐⭐⭐⭐ - "Very good product, fast delivery"
Review 2: ⭐⭐⭐ - "Average quality, expected better"
Review 3: ⭐⭐⭐⭐⭐ - "Excellent! Highly recommended"
*/



