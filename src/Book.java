import java.util.ArrayList;

public class Book extends Media {
    private int stock;
    private ArrayList<Review> reviews = new ArrayList<>();


    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void addReview(Review r){
        //    private String title;
        //    private String auteur;
        //    private String ISBN;
        //    private double price;
        reviews.add(0,r);
        reviews.add(1,r);
        reviews.add(2,r);
        reviews.add(3,r);




    }
    // notes
    public double getAverageRating (){
        double ratings= reviews.get(0).getRating()+
        reviews.get(1).getRating()+
        reviews.get(2).getRating()+
        reviews.get(3).getRating();


        ratings=ratings/4;



    return ratings ;

    }
    //notes
    public void purchase (User user){

        restock(-1);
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
