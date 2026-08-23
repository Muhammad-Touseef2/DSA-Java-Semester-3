package queue;

public interface Queue {

    public int size();

    public Object first();

    public void add(Object obj);

    public Object remove();
}
