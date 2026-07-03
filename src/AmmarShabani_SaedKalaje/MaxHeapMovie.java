package AmmarShabani_SaedKalaje;
/**
 * AMMAR SHABANİ 
 * SAED KALAJE
 */

public class MaxHeapMovie {

    // This array stores movie nodes.
    NodeMovie[] Heap;

    // size = how many movie nodes are inside the heap now.
    int size;

    // maxsize = the biggest number of movie nodes this heap can hold.
    int maxsize;

    // Make an empty movie heap with a fixed capacity.
    public MaxHeapMovie(int capacity) {
        Heap    = new NodeMovie[capacity];
        size    = 0;
        maxsize = capacity;
    }

    // Returns true when the heap has no movie nodes.
    public boolean isEmpty() {
        return size == 0;
    }

    // Find the parent position for an item in the heap array.
    private int parent(int pos)     { return (pos - 1) / 2; }

    // Find the left child position for an item in the heap array.
    private int leftChild(int pos)  { return 2 * pos + 1;   }

    // Find the right child position for an item in the heap array.
    private int rightChild(int pos) { return 2 * pos + 2;   }

    // A leaf has no children. It is already at the bottom of the heap.
    private boolean isLeaf(int pos) {
        return leftChild(pos) >= size;
    }

    // Swap two movie nodes in the heap array.
    private void swap(int a, int b) {
        NodeMovie tmp = Heap[a];
        Heap[a] = Heap[b];
        Heap[b] = tmp;
    }

    // Move a movie node down until the biggest movie id is above its children.
    private void maxHeapify(int pos) {
        if (isLeaf(pos)) return;

        int largest = pos;
        int left    = leftChild(pos);
        int right   = rightChild(pos);

        if (left  < size && Heap[left].key  > Heap[largest].key) largest = left;
        if (right < size && Heap[right].key > Heap[largest].key) largest = right;

        if (largest != pos) {
            swap(pos, largest);
            maxHeapify(largest);
        }
    }

    // Add a new movie node, then move it up until the heap order is correct.
    public void insert(NodeMovie node) {
        if (size >= maxsize) {
            throw new IllegalStateException("Heap is full.");
        }
        Heap[size] = node;
        int current = size;
        size++;

        while (current > 0 && Heap[current].key > Heap[parent(current)].key) {
            swap(current, parent(current));
            current = parent(current);
        }
    }

    // Remove and return the movie node with the biggest movie id.
    public NodeMovie extractMax() {
        if (isEmpty()) return null;
        NodeMovie popped = Heap[0];
        Heap[0] = Heap[--size];
        Heap[size] = null;
        maxHeapify(0);
        return popped;
    }

    // Search for a movie id and return the movie name.
    public String search(int movieId) {
        return searchHelper(0, movieId);
    }

    // Look at this node, then search the left side and right side.
    private String searchHelper(int index, int movieId) {
        if (index >= size || Heap[index] == null) return null;

        if (Heap[index].key == movieId) return Heap[index].value;

        String leftResult = searchHelper(leftChild(index), movieId);
        if (leftResult != null) return leftResult;

        return searchHelper(rightChild(index), movieId);
    }
}
