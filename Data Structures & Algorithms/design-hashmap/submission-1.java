class MyHashMap {

    class HMNode {
        int key, val;
        HMNode next;

        public HMNode(int key, int val, HMNode next) {
            this.key = key;
            this.val = val;
            this.next = next;
        }

        public HMNode() {
            this(-1, -1, null);
        }
    }

    HMNode[] data;

    public MyHashMap() {
        this.data = new HMNode[1000];
        for (int i = 0; i < 1000; i++) {
            this.data[i] = new HMNode();
        }
    }
    
    public void put(int key, int value) {
        int index = hash(key);
        HMNode curr = this.data[index];
        while (curr.next != null) {
            if (curr.next.key == key) {
                curr.next.val = value;
                return;
            }
            curr = curr.next;
        }
        curr.next = new HMNode(key, value, null);
    }
    
    public int get(int key) {
        int index = hash(key);
        HMNode curr = this.data[index];
        while (curr.next != null) {
            if (curr.next.key == key) {
                return curr.next.val;
            }
            curr = curr.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        int index = hash(key);
        HMNode curr = this.data[index];
        while (curr.next != null) {
            if (curr.next.key == key) {
                curr.next = curr.next.next;
                return;
            }
            curr = curr.next;
        }
    }

    private int hash(int key) {
        return key % data.length;
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */