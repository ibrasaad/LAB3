public class AcademicBook extends Book{
    private String subject;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
    public String getMediaType() {
        return "AcademicBook";
    }

    @Override
    public String toString() {
        return super.toString()+ "\n" +
                "Subject: " + getSubject() + "\n" +
                "Media Type: " + getMediaType();
    }
}

