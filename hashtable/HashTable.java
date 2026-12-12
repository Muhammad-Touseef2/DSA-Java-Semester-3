class Country {

    String name, language;
    long population;

    public Country(String name, String language, long population) {
        this.name = name;
        this.language = language;
        this.population = population;
    }

    public String toString() {
        return "Name: " + name + ", " + "Language: " + language + ", " + "Population: " + population;
    }

}

public class HashTable {
    private class Entry {
        Object key, value;

        public Entry(Object key, Object value) {
            this.key = key;
            this.value = value;
        }
    }

    public int hash(Object key) {
        return (key.hashCode() & 0x7fffffff) % entries.length;

    }

    public Entry entries[] = new Entry[11];
    int size = 0;

    public int size() {
        return size;
    }

    public Object get(Object key) {
        return entries[hash(key)].value;
    }

    public Object put(Object key, Object value) {
        entries[hash(key)] = new Entry(key, value);
        size++;
        return null;
    }

    public Object remove(Object key) {
        Object rem = entries[hash(key)].value;
        entries[hash(key)] = null;
        size--;
        return rem;
    }

    public static void main(String[] args) {
        Country c1 = new Country("Pakistan", "Urdu", 200000000);
        Country c2 = new Country("India", "hindustani", 500000000);
        Country c3 = new Country("Italy", "italian", 300000000);
        Country c4 = new Country("Afghanistan", "afghani", 400000000);
        Country c5 = new Country("Saudi Arabia", "arabi", 100000000);

        HashTable ht = new HashTable();
        ht.put("pk", c1);
        ht.put("id", c2);
        ht.put("it", c3);
        ht.put("ag", c4);
        ht.put("sa", c5);

        System.out.println(ht.get("pk"));
        System.out.println("Size is : " + ht.size());
        System.out.println(ht.remove("id"));
        System.out.println("Size is : " + ht.size());

    }
}