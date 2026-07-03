package AmmarShabani_SaedKalaje;

/**
 * AMMAR SHABANİ 
 * SAED KALAJE
 */
public class Node {
    // key = similarity score. Bigger score means the user is more similar.
    double key;   

    // value = user id. This tells us which user has this score.
    int value;    


    // Make one node that stores a score and the user id for that score.
    public Node(double key, int value) {
        this.key = key;
        this.value = value;
    }
}
