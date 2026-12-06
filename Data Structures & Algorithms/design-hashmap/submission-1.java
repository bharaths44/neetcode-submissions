class MyHashMap {
    List<Integer> keyl = new ArrayList<>();
    List<Integer> valuel = new ArrayList<>();

    public MyHashMap() {}

    public void put(int key, int value) {
        if (!keyl.contains(key)) {
            keyl.add(key);
            valuel.add(value);
        } else {
            valuel.set(keyl.indexOf(key), value);
        }
    }

    public int get(int key) {
        if (!keyl.contains(key))
            return -1;
        else
            return valuel.get(keyl.indexOf(key));
    }

    public void remove(int key) {
        if (keyl.contains(key)) {
            valuel.remove(keyl.indexOf(key));
            keyl.remove(Integer.valueOf(key));
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */