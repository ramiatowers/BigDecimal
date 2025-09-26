import java.util.Arrays;

public class IntVector implements IntList {
    private int[] data;
    private int size;

    public IntVector() {
        this.data = new int[20]; // capacidad inicial 20
        this.size = 0;
    }

    @Override
    public void add(int number) {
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
        int newCap = oldCap * 2;       // duplica
        if (newCap == 0) newCap = 1;   // defensivo
        data = Arrays.copyOf(data, newCap);
    }

    private void checkIndex(int idx) {
        if (idx < 0 || idx >= size) {
            throw new IndexOutOfBoundsException("Index: " + idx + ", size: " + size);
        }
    }
}
