package AmmarShabani_SaedKalaje;
/**
 * AMMAR SHABANİ 
 * SAED KALAJE
 */

public class MaxHeap {

    // This array stores the heap items.
    Node[] Heap;

    // size = how many items are inside the heap now.
    int size;

    // maxsize = the biggest number of items this heap can hold.
    int maxsize;

    // Make an empty heap with a fixed capacity.
    public MaxHeap(int capacity) {
        Heap    = new Node[capacity];
        size    = 0;
        maxsize = capacity;
    }

    // Returns true when the heap has no items.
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

    // Swap two items in the heap array.
    private void swap(int a, int b) {
        Node tmp = Heap[a];
        Heap[a] = Heap[b];
        Heap[b] = tmp;
    }

    // Move an item down until the biggest key is above its children.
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

    // Add a new node, then move it up until the heap order is correct.
    public void insert(Node node) {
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

    // Remove and return the node with the biggest key.
    public Node extractMax() {
        if (isEmpty()) return null;
        Node popped = Heap[0];
        Heap[0] = Heap[--size];
        Heap[size] = null;
        maxHeapify(0);
        return popped;
    }

    // Print all nodes in the heap.
    public void Print() {
        printHelper(0);
    }

    // Helper method for Print(). It visits the heap like a tree.
    private void printHelper(int index) {
        if (index >= size) return;
        printHelper(leftChild(index));
        printHelper(rightChild(index));
        System.out.println(" key: " + Heap[index].key + "  value: " + Heap[index].value);
    }
}
