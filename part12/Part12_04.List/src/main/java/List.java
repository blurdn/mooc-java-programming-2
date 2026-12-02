public class List<T> {
    private T[] values = (T[]) new Object[10];
    private int freeIndex = 0;

    public void add(T value) {
        if (freeIndex >= values.length) {
            grow();
        }

        values[freeIndex] = value;
        freeIndex++;
    }

    private void grow() {
        int newLength = values.length + values.length / 2;

        var newValues = (T[]) new Object[newLength];

        for (int i = 0; i < values.length; i++) {
            newValues[i] = values[i];
        }
    }
}
