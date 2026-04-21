

public class Movie
{
    String title;
    String cast;
    String director;
    String overview;
    int runtime;
    double rating;

    public Movie(String title, String cast, String director, String overview, int runtime, double rating)
    {
        this.title = title;
        this.cast = cast;
        this.director = director;
        this.overview = overview;
        this.runtime = runtime;
        this.rating = rating;
    }

    public double getRating() {
        return rating;
    }

    public int getRuntime() {
        return runtime;
    }

    public String getCast() {
        return cast;
    }

    public String getDirector() {
        return director;
    }

    public String getOverview() {
        return overview;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString()
    {
        return "TITLE: " + title + "\nCAST: " + cast + "\nDIRECTOR: " + director + "\nOVERVIEW: " + overview + "\nRUNTIME: " + runtime + "\nUSER RATING: " + rating;
    }
}
