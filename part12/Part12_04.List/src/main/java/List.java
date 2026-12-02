import java.util.StringJoiner;

public class List<T> {
    private T[] values = (T[]) new Object[10];
    private int freeIndex = 0;

    public void add(T value) {
        if (value == null) return;

        if (freeIndex >= values.length) {
            grow();
        }

        values[freeIndex] = value;
        freeIndex++;
    }

    public boolean contains(T value) {
        return (findValueIndex(value) >= 0);
    }

    public void remove(T value) {
        int valueIndex = findValueIndex(value);
        if (valueIndex < 0) return;

        remove(valueIndex);
    }

    public void remove(int toRemoveIndex) {
        validateIndex(toRemoveIndex);

        values[toRemoveIndex] = null;
        moveValuesLeft(toRemoveIndex + 1);

        freeIndex--;
        values[freeIndex] = null;
    }

    public T get(int index) {
        validateIndex(index);

        return values[index];
    }

    public int size() {
        return freeIndex;
    }

    public int findValueIndex(T value) {
        for (int i = 0; i < values.length; i++) {
            T listValue = values[i];
            if (listValue != null && listValue.equals(value)) {
                return i;
            }
        }

        return -1;
    }

    private void moveValuesLeft(int startingIndex) {
        for (int i = startingIndex; i < values.length; i++) {
            values[i - 1] = values[i];
        }
    }

    private void validateIndex(int index) {
        if (index < 0 || index >= freeIndex) {
            throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }

        if (values[index] == null) {
            throw new NullPointerException("Value at index " + index + " is null.");
        }
    }

    private void grow() {
        int newLength = values.length + values.length / 2;
        T[] newValues = (T[]) new Object[newLength];

        System.arraycopy(values, 0, newValues, 0, values.length);

        values = newValues;
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");

        for (int i = 0; i < values.length; i++) {
            T value = values[i];
            if (value == null) continue;
            sj.add(value.toString());
        }

        return sj.toString();
    }
}
