package AmmarShabani_SaedKalaje;

/**
 * AMMAR SHABANİ 
 * SAED KALAJE
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JComboBox;

public class MovieSearch {

    // This array keeps all movie names from the CSV file.
    private String[] movieNames;

    // Read the movie file when this object is created.
    public MovieSearch(String filePath) {
        movieNames = populateMovieNames(filePath);
    }

    // Read movie names from the file and put them in an array.
    private String[] populateMovieNames(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int numMovies = getNumMovies(filePath) - 1; // Exclude the header line
            String[] names = new String[numMovies];
            br.readLine(); // Skip the header line
            int index = 0;
            while ((line = br.readLine()) != null) {
                String[] columns = line.split(",");
                if (columns.length >= 2) {
                    String movieName = columns[1].trim(); // Get the value of the second column (movie's name)
                    names[index] = movieName;
                    index++;
                }
            }
            return names;
        } catch (IOException e) {
            e.printStackTrace();
            return new String[0];
        }
    }

    // Count how many lines are in the movie file.
    private int getNumMovies(String filePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            int count = 0;
            while (br.readLine() != null) {
                count++;
            }
            return count;
        }
    }

    // Find the movie name in the array and return its line number.
    // If the movie is not found, return -1.
    public int searchMovieLineNumber(String movieName) {
        for (int i = 0; i < movieNames.length; i++) {
            if (movieNames[i].equals(movieName)) {
                return i + 1; // Add 1 to account for the header line
            }
        }
        return -1; // Movie not found
    }
}
