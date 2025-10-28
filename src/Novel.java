public class Novel extends Book {
    private String genere;


    public String getGenere() {
        return genere;
    }

    public void setGenere(String genere) {
        this.genere = genere;
    }

    public String getMediaType() {
        return "Novel";
    }

    @Override
    public String toString() {
            return  "Title: " + getTitle() + "\n" +
                    "Genere: " + getGenere() + "\n" +
                    "MediaType: " + getMediaType() + "\n";


    }
}
