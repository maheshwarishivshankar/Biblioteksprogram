package Biblioteksprogram;

public class Book {

    private String title;
    private String author;
    private boolean borrowed;

    public static final String[] Book = {
            "Java från grunden",   // index 0
            "Clean Code",          // index 1
            "Databasteknik"        // index 2
    };


    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }



    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    public String getBookingDescription() {

       /* int index;
        var swedishText = "";
        if (this.borrowed) {
            index = 1; //true
            swedishText = "Utlånad" + this.author;
        } else {
            index = 0;//false
            swedishText = "Tillgänglig" + this.author;
        }
        String activityName = Book[index];

        return activityName + ", " + this.author + " boken har, "
                + swedishText + ".";*/
        String status;
        if (this.borrowed) {
            status = "Utlånad";
        } else {
            status = "Tillgänglig";
        }

        return this.title + ", " + this.author + " boken har status :  "
                + status + ".";
    }
}