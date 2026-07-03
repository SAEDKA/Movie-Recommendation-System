package AmmarShabani_SaedKalaje;
/**
 * AMMAR SHABANİ 
 * SAED KALAJE
 */
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserMovieMatrixReader {

    // Read a CSV file and change it into a 2D int array.
    // Each row is a user. Each column is a movie rating.
    public static int[][] readExcel(String filePath) {
        int[][] matrix = new int[0][0]; // create new empty matrx
        try {
            File file = new File(filePath);
            FileInputStream fis = new FileInputStream(file);
            Scanner scanner = new Scanner(fis);

            List<String[]> lines = new ArrayList<>();
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                // Ignore empty lines so they do not break the matrix.
                if (!line.isEmpty()) {
                    lines.add(line.split(","));
                }
            }
            scanner.close();
            fis.close();

            if (lines.isEmpty()) return matrix;

            int numRows = lines.size(); //users
            int numCols = lines.get(0).length; //movies
            matrix = new int[numRows][numCols];

            for (int i = 0; i < numRows; i++) {
                String[] values = lines.get(i);
                for (int j = 0; j < numCols && j < values.length; j++) {
                    try {
                        matrix[i][j] = Integer.parseInt(values[j].trim());
                    } catch (NumberFormatException e) {
                        // If a value is not a number, use 0 as a safe rating.
                        matrix[i][j] = 0;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return matrix;
    }

    // Print the matrix on the console so we can check the data.
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int element : row) {
                System.out.print(element + "\t");
            }
            System.out.println();
        }
    }

    // Compare two users by their movie ratings.
    // The answer is bigger when the users have more similar ratings.
    public static double cosineSimilarity(int[] vectorA, int[] vectorB) {
        double dotProduct = 0.0;
        double normA      = 0.0;
        double normB      = 0.0;

        int len = Math.min(vectorA.length, vectorB.length);
        for (int i = 0; i < len; i++) {
            dotProduct += (double) vectorA[i] * vectorB[i];
            normA      += (double) vectorA[i] * vectorA[i];
            normB      += (double) vectorB[i] * vectorB[i];
        }

        // If one user has no ratings, similarity is 0.
        if (normA == 0.0 || normB == 0.0) return 0.0;
        return dotProduct / (Math.sqrt(normA) * Math.sqrt(normB));
    }

    // Print the users with the biggest similarity scores.
    public static void printMaxUsers(int numUsers, MaxHeap heap) {
        for (int i = 0; i < numUsers; i++) {
            Node maxNode = heap.extractMax();
            if (maxNode == null) break;
            System.out.println("User ID: " + maxNode.value + ", Similarity: " + maxNode.key);
        }
    }
}

