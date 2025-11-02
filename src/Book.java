import java.util.ArrayList;
import java.util.Scanner;

public class Book extends Media {
    private int stock;
    private ArrayList<Review> reviews = new ArrayList<>();


    public int getStock() {
        return stock;
    }                                                   //8

    public void setStock(int stock) {
        this.stock = stock;
    }                                                   //8

    public void addReview(Review r){
        //    private String title;
        //    private String auteur;
        //    private String ISBN;
        //    private double price;
        reviews = new ArrayList<>();
        reviews.add(r);
    }
    // notes
    public double getAverageRating (){
        double avgrating=0;

        for (int i=0; i< reviews.size(); i++){
            avgrating=avgrating+reviews.get(i).getRating();  //4
        }

     return avgrating/reviews.size() ;
    }
    //notes
    public void purchase (User user){
        user.setPurcahseMedialist(user.getShoppingCart());
    }

    public boolean isBestSeller () {
        if(getAverageRating() > 4.5) {
            return true;
        }
    return false;
    }

    public void restock(int quantity){
        setStock(stock+1);

    }
    public String getMediaType() {
        if(isBestSeller()) {
            return "BestSellingBook";
        }
        return "Book";
    }

    @Override
    public String toString() {
        return   super.toString()+ "\n" +
                "Stock: " + getStock() + "\n" +
                "AverageRating: " + getAverageRating() + "\n";
    }
}
