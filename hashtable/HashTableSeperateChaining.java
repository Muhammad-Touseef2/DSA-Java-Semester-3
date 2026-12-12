
public class HashTableSeperateChaining {

    private static class Entry {
        Object key, value;
        Entry next;

        Entry(Object key, Object value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry[] entries;
    private int size;
    private float loadfactor;

    public HashTableSeperateChaining(int capacity, float loadfactor) {
        entries = new Entry[capacity];
        this.loadfactor = loadfactor;
    }

    public HashTableSeperateChaining(int capacity) {
        this(capacity, 0.75F);
    }

    public HashTableSeperateChaining() {
        this(101, 0.75F);
    }

    public int hash(Object key) {
        if (key == null) {
            throw new IllegalArgumentException();
        }
        return (key.hashCode() & 0x7FFFFFFF) % entries.length;
    }

    public Object get(Object key) {
        int h = hash(key);
        Entry entry = entries[h];

        while (entry != null) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
            entry = entry.next;
        }
        return null;
    }

    public Object put(Object key, Object value) {
        if (size > loadfactor * entries.length) {
            rehash();
        }

        int h = hash(key);

        // 1. If the key already exists, update its value
        for (Entry entry = entries[h]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                Object oldValue = entry.value;
                entry.value = value;
                return oldValue;
            }
        }

        // 2. Otherwise insert a new entry at the head of the list
        entries[h] = new Entry(key, value, entries[h]);
        size++;
        return null;
    }

    public Object remove(Object key) {
        int h = hash(key);
        Entry prev = null;
        Entry entry = entries[h];

        while (entry != null) {
            if (entry.key.equals(key)) {
                if (prev == null) {
                    entries[h] = entry.next;
                } else {
                    prev.next = entry.next;
                }
                size--;
                return entry.value;
            }
            prev = entry;
            entry = entry.next;
        }
        return null;
    }

    private void rehash() {
        Entry[] oldEntries = entries;
        entries = new Entry[oldEntries.length * 2 + 1];

        for (Entry head : oldEntries) {
            Entry entry = head;

            while (entry != null) {
                Entry next = entry.next;
                int h = hash(entry.key);

                entry.next = entries[h];
                entries[h] = entry;

                entry = next;
            }
        }
    }

    public int size() {
        return size;
    }

    public static void main(String[] args) {
        HashTableSeperateChaining map = new HashTableSeperateChaining();

        map.put("Apple", 100);
        map.put("Banana", 200);
        map.put("Mango", 300);

        System.out.println("Apple: " + map.get("Apple"));
        System.out.println("Banana: " + map.get("Banana"));
        System.out.println("Mango: " + map.get("Mango"));

        map.put("Apple", 150);
        System.out.println("Updated Apple: " + map.get("Apple"));

        map.remove("Banana");
        System.out.println("After removing Banana: " + map.get("Banana"));

        System.out.println("Size: " + map.size());
    }
}

