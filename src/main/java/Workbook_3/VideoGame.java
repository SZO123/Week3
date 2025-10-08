package Workbook_3;

public class VideoGame {
    private String title;
    private String platform;
    private String genre;
    private int year;
    private double rating;

    public VideoGame(String title, String platform, int year, String genre, double rating) {
        this.title = title;
        this.platform = platform;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }

    public String getTitle() {
        return title;
    }

    public String getPlatform() {
        return platform;
    }

    public String getGenre() {
        return genre;
    }

    public int getYear() {
        return year;
    }

    public double getRating() {
        return rating;
    }

    public String toCsv() {
        return title + "," + platform + "," + genre + "," + year + "," + rating;
    }
}
