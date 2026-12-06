
class MyHashSet {
    private final List<Integer> list = new ArrayList<>();

    public MyHashSet() {
    }

    public void add(int key) {
        // A set stores each key at most once.
        if (!contains(key)) {
            list.add(key);
        }
    }

    public void remove(int key) {
        // Pass an Integer to remove by value.
        list.remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        for (int n : list) {
            if (n == key) {
                return true;
            }
        }
        return false;
    }
}