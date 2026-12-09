import java.util.ArrayList;
import java.util.List;

public class HashMap<K, V> {
    private List<Pair<K, V>>[] values = new List[10];
    int valuesStored = 0;

    public void add(K key, V value) {
        int hashValue = getHashValue(key);

        var list = getListFromIndex(hashValue);
        int index = getKeyListIndex(key, list);

        if (index < 0) {
            var pair = new Pair<>(key, value);
            list.add(pair);
            valuesStored++;
        } else {
            list.get(index).setValue(value);
        }

        if ((double) valuesStored / values.length >= 0.75) {
            grow();
        }
    }

    public V get(K key) {
        int hashValue = getHashValue(key);

        var list = getListFromIndex(hashValue);
        int index = getKeyListIndex(key, list);

        return list.get(index).getValue();
    }

    private void grow() {
        // this code sucks but I'm really tired rn
        // TODO: fix this mess
        int newLength = values.length * 2;

        List<Pair<K, V>>[] newValues = new List[newLength];

        for (List<Pair<K, V>> value : values) {
            if (value == null) {
                continue;
            }
            for (Pair<K, V> pair : value) {
                if (pair == null) {
                    continue;
                }

                K key = pair.getKey();
                int hashValue = key.hashCode() % newLength;

                var list = getListFromIndex(hashValue);
                int index = getKeyListIndex(key, list);
                if (index < 0) {
                    var newPair = new Pair<K, V>(key, pair.getValue());
                    list.add(newPair);
                } else {
                    list.get(index).setValue(pair.getValue()); // useless
                }
            }
        }

        values = newValues;
    }

    private int getHashValue(K key) {
        return key.hashCode() % values.length;
    }

    private List<Pair<K, V>> getListFromIndex(int index) {
        if (index >= values.length) {
            throw new ArrayIndexOutOfBoundsException("Index " + index + " is out of bounds.");
        }

        var list = values[index];

        if (list == null) {
            list = new ArrayList<>();
        }

        return list;
    }

    private int getKeyListIndex(K key, List<Pair<K, V>> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) != null && list.get(i).getKey().equals(key)) {
                return i;
            }
        }

        return -1;
    }
}
