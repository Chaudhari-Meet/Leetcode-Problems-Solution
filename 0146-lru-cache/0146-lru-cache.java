class LRUCache {
    public class Node{
        int key,val;
        Node prev , next;

        Node(int key , int val){
            this.key = key;
            this.val = val;
        }
    }
    private final int capacity;
    private final Map<Integer,Node> map;
    private final Node head;
    private final Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0,0);
        this.tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if(!map.containsKey(key)) return -1;
        Node n = map.get(key);
        remove(n);
        AddToFront(n);
        return n.val;
    }

    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node exist = map.get(key);
            exist.val = value;
            remove(exist);
            AddToFront(exist);
        }else{
            if(map.size() == capacity){
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key,value);
            map.put(key,newNode);
            AddToFront(newNode);
        }
    }
    public void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void AddToFront(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */