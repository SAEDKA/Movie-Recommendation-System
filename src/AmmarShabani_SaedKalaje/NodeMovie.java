package AmmarShabani_SaedKalaje;
/**
 * AMMAR SHABANİ 
 * SAED KALAJE
 */
public class NodeMovie {
    // key = movie id from the CSV file.
    int key;     

    // value = movie name/title.
    String value; 



    // Make one movie node that stores the movie id and movie name.
    public NodeMovie(int key, String value) {
        this.key = key;
        this.value = value;
    }
}
