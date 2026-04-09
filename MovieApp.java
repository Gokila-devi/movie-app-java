import java.util.Scanner;

public class MovieApp {

    public static void insertionSort(Movie[] movies) {
        for (int i = 1; i < movies.length; i++) {
            Movie key = movies[i];
            int j = i - 1;
            while (j >= 0 && movies[j].rating < key.rating) {
                movies[j + 1] = movies[j];
                j--;
            }
            movies[j + 1] = key;
        }
    }

    public static int linearSearch(Movie[] movies, String name) {
        for (int i = 0; i < movies.length; i++) {
            if (movies[i].name.equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    public static void displayMovies(Movie[] movies) {
        System.out.println("\nSorted Movies by Rating:");
        for (Movie m : movies) {
            System.out.println(m.name + " - Rating: " + m.rating);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of movies: ");
        int n = sc.nextInt();
        sc.nextLine();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter movie name: ");
            String name = sc.nextLine();
            System.out.print("Enter rating: ");
            double rating = sc.nextDouble();
            sc.nextLine();
            movies[i] = new Movie(name, rating);
        }

        insertionSort(movies);
        displayMovies(movies);

        System.out.print("\nEnter movie name to search: ");
        String searchName = sc.nextLine();
        int index = linearSearch(movies, searchName);

        if (index != -1) {
            System.out.println("Movie Found: " + movies[index].name +
                               " with Rating: " + movies[index].rating);
        } else {
            System.out.println("Movie not found.");
        }

        sc.close();
    }
}