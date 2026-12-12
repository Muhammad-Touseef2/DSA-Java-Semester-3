public class Graph {
    int size;
    String[] vertices;
    boolean a[][];

    public Graph(String[] args) {
        size = args.length;
        vertices = new String[size];
        System.arraycopy(args, 0, vertices, 0, size);
        a = new boolean[size][size];
    }

    public void add(String v, String w) {
        int i = index(v), j = index(w);
        a[i][j] = a[j][i] = true;
    }

    public String toString() {
        if (size == 0) {
            return "{}";
        }

        StringBuffer bf = new StringBuffer("{" + vertex(0));
        for (int i = 1; i < size; i++) {
            bf.append(" " + vertex(i));
        }
        return bf + "}";
    }

    private int index(String v) {
        for (int i=0; i<size; i++){
            if(vertices[i].equals(v))
                return i;
        }
        return a.length;
    }

    private String vertex(int i) {
        StringBuffer bf = new StringBuffer(vertices[i] + ":");
        for (int j = 0; j < size; j++) {
            if (a[i][j])
                bf.append(vertices[j]);
        }
        return bf + "";
    }

    public static void main(String[] args) {
        Graph g = new Graph(new String[]{"A", "B", "C", "D"});
        g.add("A", "B");
        g.add("A", "C");
        g.add("B", "D");
        System.out.println(g);
    }
    
}
