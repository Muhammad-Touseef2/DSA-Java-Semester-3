public class HashTableLinearProbing {
    private Entry[] entries;
    private int size, used;
    private float loadfactor;
    private final Entry NIL = new Entry(null, null); // dummy

    public HashTableLinearProbing(int capacity, float loadfactor) {
        entries = new Entry[capacity];
        this.loadfactor = loadfactor;
    }

    public HashTableLinearProbing(int capacity) {
        this(capacity, 0.75F);
    }

    public HashTableLinearProbing() {
        this(101);
    }

    public Object get(Object key) {
        int h = hash(key);

        for (int i = 0; i < entries.length; i++) {
            int j = this.nextProb(h, i);
            Entry entry = entries[j];
            if (entry == null)
                break;
            if (entry == NIL)
                continue;
            if (entry.key.equals(key))
                return entry.value; // success
        }
        return null; // failure: not found
    }

    public Object put(Object key, Object value) {

        if (used > loadfactor * entries.length)
            rehash();

        int h = hash(key);

        for (int i = 0; i < entries.length; i++) {
            int j = nextProb(h, i);
            Entry entry = entries[j];
            if (entry == null) {
                entries[j] = new Entry(key, value);
                ++size;
                ++used;
                return null; // insertion successful
            }

            if (entry == NIL)
                continue;
            if (entry.key.equals(key)) {
                Object oldValue = entry.value;
                entries[j].value = value; // Update successful
                return oldValue;
            }
        }
        return null; // failure table overflow
    }

    public Object remove(Object key) {
        int h = hash(key);

        for (int i = 0; i < entries.length; i++) {
            int j = nextProb(h, i);
            Entry entry = entries[j];
            if (entry == null)
                break;
            if (entry == NIL)
                continue;
            if (entry.key.equals(key)) {
                Object temp = entry.value;
                entries[j] = NIL;
                --size;
                return temp;
            }
        }
        return null;
    }

    public int size() {
        return size;
    }

    private class Entry {
        Object key, value;

        Entry(Object key, Object value) {
            this.key = key;
            this.value = value;
        }
    }

    private int hash(Object key) {
        return (key.hashCode() & 0x7FFFFFFF) % entries.length;
    }

    public int nextProb(int h, int i) {
        return (h + i) % entries.length; // linear probing
    }

    private void rehash() {
        Entry[] oldEntries = entries;
        entries = new Entry[2 * oldEntries.length + 1];

        for (int i = 0; i < oldEntries.length; i++) {
            Entry entry = oldEntries[i];

            if (entry == null || entry == NIL)
                continue;
            int h = hash(entry.key);

            for (int j = 0; j < entries.length; j++) {
                int k = nextProb(h, j);

                if (entries[k] == null) {
                    entries[k] = entry;
                    break;
                }
            }
        }
        used = size;
    }

    public static void main(String[] args) {
        Country c1 = new Country("Pakistan", "Urdu", 25000000);
        Country c2 = new Country("India", "Hindi", 1000000000);
        Country c3 = new Country("South Africa", "Spanish", 3500000);
        Country c4 = new Country("USA", "English", 200000000);
        Country c5 = new Country("Canada", "English", 5000000);

        HashTableLinearProbing h1 = new HashTableLinearProbing();

        h1.put(124, c1);
        h1.put(127, c2);
        h1.put(340, c3);
        h1.put(01, c4);
        h1.put(03, c5);
        // h1.put(03, c5);

        System.out.println(h1.get(01));
        System.out.println();
        System.out.println(h1.get(03));
        System.out.println();
        System.out.println(h1.get(127));

    }
}