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
            System.out.println(Arrays.toString(info));
            title = info[0];
            System.out.println(title);
            cast = info[1];
            System.out.println(cast);
            director = info[2];
            System.out.println(director);
            overview = info[3];
            System.out.println(overview);
            runtime = Integer.parseInt(info[4]);
            System.out.println(runtime);
            rating = Double.parseDouble(info[5]);
            System.out.println(rating);
            movies.add(new Movie(title, cast, director, overview, runtime, rating));
        }
        System.out.println("Number of movies: " + movies.size());
        System.out.println();
        System.out.println(movies.get(2));
        System.out.println();
        System.out.println(movies.get(4998));
    }
}
