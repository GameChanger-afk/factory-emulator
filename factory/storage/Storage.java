package factory.storage;

import java.util.ArrayList;
import java.util.List;

public class Storage<T> {
    private final int limit;
    private final List<T> items = new ArrayList<>();

    public Storage(int limit){
        this.limit = limit;
    }

    public synchronized void put(T item) throws InterruptedException{
        while(items.size() >= limit){
            wait();
        }

        items.add(item);
        notifyAll();
    }

    public synchronized T get() throws InterruptedException {
        while(items.isEmpty()){
            wait();
        }
        T item = items.remove(0);
        notifyAll();
        return item;
    }

    public synchronized int size(){
        return items.size();
    }

}
