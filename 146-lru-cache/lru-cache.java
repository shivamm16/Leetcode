class LRUCache {
    Map<Integer, Integer> map;
    Queue<Integer> q;
    Map<Integer, Integer> ignore;
    int capacity;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        ignore = new HashMap<>();
        q = new LinkedList<>();
        this.capacity = capacity;
    }

    public int get(int key) {
        int val = map.getOrDefault(key, -1);

        if (val != -1) {
            q.add(key);

            if (q.peek() == key) {
                q.poll();
            } else {
                ignore.put(key, ignore.getOrDefault(key, 0) + 1);
            }
        }

        return val;
    }

    public void put(int key, int value) {
        if (map.size() < capacity && !map.containsKey(key)) {
            map.put(key, value);
            q.add(key);

        } else if (map.size() <= capacity && map.containsKey(key)) {
            map.put(key, value);
            get(key);

        } else {
            while (!q.isEmpty() && ignore.containsKey(q.peek())) {
                int popped = q.poll();

                ignore.put(popped, ignore.get(popped) - 1);

                if (ignore.get(popped) <= 0) {
                    ignore.remove(popped);
                }
            }

            map.remove(q.poll());
            map.put(key, value);
            q.add(key);
        }
    }
}