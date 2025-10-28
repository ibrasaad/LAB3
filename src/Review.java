public class Review {
    private String username;
    private int rating;
    private String comment;



    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "Review : " +
                "username='" + username + '\'' +
                ", rating=" + rating +
                ", comment='" + comment + '\'' ;
    }
}
