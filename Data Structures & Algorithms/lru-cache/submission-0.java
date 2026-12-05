class LRUCache {

    LinkedHashMap<Integer, Integer> cache = new LinkedHashMap<>();
    int capacity = 0;

    public LRUCache(int capacity) {
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if (cache.containsKey(key)) {
            int value = cache.remove(key);
            cache.put(key, value);
            return value;
        }
        return -1;
    }
    
    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            cache.remove(key);
        }
        cache.put(key, value);
        if (cache.size() > capacity) {
            int key1 = cache.keySet().iterator().next();
            cache.remove(key1);
        }
    }
}
