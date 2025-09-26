import java.util.Arrays;

public class IntArrayList implements IntList {
    private int[] data;
    private int size;

    public IntArrayList(){
        this.data = new int[10];
        this.size = 0;
    }

    @Override
    public void add (int number) {
        ensureCapacityForOneMore();
        data[size++] = number;
    }

    @Override
    public int get(int id) {
        checkIndex(id);
        return data[id];
    }

    @Override
    public int size() {
        return size;
    }

    private void ensureCapacityForOneMore() {
        if (size < data.length) return;
        int oldCap = data.length;
        // +50% (redondeando hacia arriba)
        int newCap = (int) Math.ceil(oldCap * 1.5);
        if (newCap == oldCap) newCap++; // por si oldCap es 0 (defensivo)
        data = Arrays.copyOf(data, newCap);
    }

    private void checkIndex(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException("Index: " + idx + ", size: " + size);
        }
    }
}