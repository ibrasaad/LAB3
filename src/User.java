import java.util.ArrayList;

public class User {
    private String username;
    private String email;
    private ArrayList <Media> purcahseMedialist = new ArrayList<>();
    private ArrayList <Media> ShoppingCart = new ArrayList<>();// Media [] ShoppingCart;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Media> getPurcahseMedialist()
    {
        return purcahseMedialist;
    }

    public void setPurcahseMedialist(ArrayList<Media> purcahseMedialist) {
        this.purcahseMedialist = purcahseMedialist;

    }



    public ArrayList<Media> getShoppingCart() {
        return ShoppingCart;
    }

    public void setShoppingCart(ArrayList<Media> shoppingCart) {

        ShoppingCart = shoppingCart;
    }

    public void addToCart(Media media){
        if(this.ShoppingCart == null){
            this.ShoppingCart = new ArrayList<>();
        }
        this.ShoppingCart.add(media);

    }
    public void RemoveFromCart(Media media){
        if(this.ShoppingCart != null){
            this.ShoppingCart.remove(media);
        }
    }
    public void CheckOut(){
        if(this.ShoppingCart == null){
            System.out.println(" Shopping Cart is Empty");
        }
        else{
            System.out.println("PurcahseMedialist is : "+getPurcahseMedialist());
            se
        }
    }

    @Override
    public String toString() {
        return "Username: " + getUsername() + "\n" +
                "Email: " + getEmail() + "\n" +
                "ShoppingCart: " + getShoppingCart() + "\n" +
                "PurcahseMedialist : " + getPurcahseMedialist() + "\n" ;
    }
}
