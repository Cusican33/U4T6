import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;
import java.util.ArrayList;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        String title;
        String cast;
        String director;
        String overview;
        String line;
        String test;
        int runtime;
        double rating = 0.5;
        ArrayList<Movie> movies = new ArrayList<Movie>();
        File movieData = new File("movies_data.csv");
        Scanner sc = new Scanner(movieData);
        while (sc.hasNextLine())
        {
            line = sc.nextLine();
            String[] info = line.split(",");
            title = info[0];
            cast = info[1];
            director = info[2];
            overview = info[3];
            runtime = Integer.parseInt(info[4]);
            rating = Double.parseDouble(info[5]);
            movies.add(new Movie(title, cast, director, overview, runtime, rating));
        }

        System.out.println("Number of movies: " + movies.size());
        System.out.println();
        System.out.println(movies.get(2));
        System.out.println();
        System.out.println(movies.get(4998));
        System.out.println();

        double avRun = 0;
        int totalRun = 0;
        double avRat = 0;
        double totalRat = 0;
        for (int i = 0; i < movies.size(); i++)
        {
            totalRun += movies.get(i).getRuntime();
            totalRat += movies.get(i).getRating();
        }
        avRun = totalRun / 4999;
        avRat = totalRat / 4999;
        System.out.println("Average runtime: " + avRun);
        System.out.println("Average rating: " + avRat);
    }
}
