public class Queue {

    private int[] elements;
    private int head;
    private int tail;
    private int size;
    private int capacity;

    //Constructor without arguments
    public Queue() {
        this(100);
    }

    //Constructor with arguments
    public Queue(int capacity) {
        if (capacity <= 0) {
            this.capacity = 100;
        } else {
            this.capacity = capacity;
        }

        elements = new int[this.capacity];
        head = 0;
        tail = 0;
        size = 0;
    }

    // Insert at the tail in constant time.
    public boolean insert(int value) {
        if (size == capacity) {
            return false;
        }

        elements[tail] = value;
        tail = (tail + 1) % capacity;
        size++;

        return true;
    }

    //Remove Method
    public int remove() {
        if (isEmpty()) {
            return Integer.MIN_VALUE;
        }

        int value = elements[head];
        head = (head + 1) % capacity;
        size--;

        return value;
    }

    //Merge Method
    public boolean merge(Queue other) {
        if (other == null) {
            return false;
        }

        if (other.size > this.capacity - this.size) {
            return false;
        }

        int index = other.head;
        // A self-merge must copy exactly the original elements.
        int count = other.size;
        for (int i = 0; i < count; i++) {
            this.insert(other.elements[index]);
            index = (index + 1) % other.capacity;
        }

        return true;
    }

    //Concatenate Method
    public Queue concatenate(Queue other) {
        if (other == null) {
            Queue result = new Queue(this.capacity);
            int index = this.head;

            for (int i = 0; i < this.size; i++) {
                result.insert(this.elements[index]);
                index = (index + 1) % this.capacity;
            }

            return result;
        }

        Queue result = new Queue(this.capacity + other.capacity);

        int index1 = this.head;
        for (int i = 0; i < this.size; i++) {
            result.insert(this.elements[index1]);
            index1 = (index1 + 1) % this.capacity;
        }

        int index2 = other.head;
        for (int i = 0; i < other.size; i++) {
            result.insert(other.elements[index2]);
            index2 = (index2 + 1) % other.capacity;
        }

        return result;
    }

    //Invert Method
    public Queue invert() {
        Queue result = new Queue(this.capacity);

        for (int i = 0; i < this.size; i++) {
            int index = (this.head + this.size - 1 - i + this.capacity) % this.capacity;
            result.insert(this.elements[index]);
        }

        return result;
    }

    //toString Method
    @Override
    public String toString() {
        if (isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        int index = head;

        for (int i = 0; i < size; i++) {
            sb.append(elements[index]);
            if (i < size - 1) {
                sb.append(" ");
            }
            index = (index + 1) % capacity;
        }

        return sb.toString();
    }

    @Override
    public int hashCode() {
        int result = capacity;
        for (int i = 0; i < size; i++) {
            result = 31 * result + elements[(head + i) % capacity];
        }
        return result;
    }

    //Equals Method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Queue)) {
            return false;
        }

        Queue other = (Queue) obj;

        if (this.capacity != other.capacity) {
            return false;
        }

        if (this.size != other.size) {
            return false;
        }

        int index1 = this.head;
        int index2 = other.head;

        for (int i = 0; i < this.size; i++) {
            if (this.elements[index1] != other.elements[index2]) {
                return false;
            }

            index1 = (index1 + 1) % this.capacity;
            index2 = (index2 + 1) % other.capacity;
        }

        return true;
    }

    //isEmpty Method
    public boolean isEmpty() {
        return size == 0;
    }

    //Size Method
    public int size() {
        return size;
    }

    //Main Method
    public static void main(String[] args) {

        // Test 1: Check behavior of a newly created empty queue
        System.out.println("----- TEST 1: Empty queue -----");
        Queue q1 = new Queue(5);
        System.out.println("q1 is empty: " + q1.isEmpty());
        System.out.println("q1 size: " + q1.size());
        System.out.println("q1: '" + q1.toString() + "'");

        // Test 2: Insert elements into the queue and verify size/content
        System.out.println("\n----- TEST 2: Insert elements -----");
        System.out.println(q1.insert(10));
        System.out.println(q1.insert(20));
        System.out.println(q1.insert(30));
        System.out.println("q1: " + q1);
        System.out.println("q1 size: " + q1.size());
        System.out.println("q1 is empty: " + q1.isEmpty());

        // Test 3: Remove elements and verify FIFO order
        System.out.println("\n----- TEST 3: Remove elements (FIFO) -----");
        System.out.println(q1.remove());
        System.out.println(q1.remove());
        System.out.println("q1: " + q1);
        System.out.println("q1 size: " + q1.size());

        // Test 4: Try removing from an empty queue
        System.out.println("\n----- TEST 4: Remove from empty queue -----");
        Queue q2 = new Queue(3);
        System.out.println(q2.remove());

        // Test 5: Insert elements until the queue becomes full
        System.out.println("\n----- TEST 5: Insert until full -----");
        System.out.println(q2.insert(1));
        System.out.println(q2.insert(2));
        System.out.println(q2.insert(3));
        System.out.println(q2.insert(4));
        System.out.println("q2: " + q2);
        System.out.println("q2 size: " + q2.size());

        // Test 6: Verify circular queue behavior after removals and new insertions
        System.out.println("\n----- TEST 6: Circular behavior -----");
        Queue q3 = new Queue(5);
        q3.insert(10);
        q3.insert(20);
        q3.insert(30);
        q3.insert(40);
        q3.insert(50);
        System.out.println("q3: " + q3);

        System.out.println(q3.remove());
        System.out.println(q3.remove());
        System.out.println("q3 after 2 removes: " + q3);

        System.out.println(q3.insert(60));
        System.out.println(q3.insert(70));
        System.out.println("q3 final: " + q3);

        // Test 7: Compare queues using equals
        System.out.println("\n----- TEST 7: Equals -----");
        Queue a = new Queue(5);
        Queue b = new Queue(5);
        Queue c = new Queue(6);

        a.insert(1);
        a.insert(2);
        a.insert(3);

        b.insert(1);
        b.insert(2);
        b.insert(3);

        c.insert(1);
        c.insert(2);
        c.insert(3);

        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.equals(c): " + a.equals(c));

        b.remove();
        b.insert(4);
        System.out.println("a.equals(b): " + a.equals(b));

        // Test 8: Merge two queues when enough space exists
        System.out.println("\n----- TEST 8: Merge success -----");
        Queue m1 = new Queue(6);
        Queue m2 = new Queue(3);

        m1.insert(10);
        m1.insert(20);

        m2.insert(30);
        m2.insert(40);

        System.out.println("m1 before merge: " + m1);
        System.out.println("m2: " + m2);
        System.out.println("merge result: " + m1.merge(m2));
        System.out.println("m1 after merge: " + m1);

        // Test 9: Merge failure when there is not enough free space
        System.out.println("\n----- TEST 9: Merge failure (not enough space) -----");
        Queue m3 = new Queue(3);
        Queue m4 = new Queue(3);

        m3.insert(1);
        m3.insert(2);

        m4.insert(3);
        m4.insert(4);

        System.out.println("merge result: " + m3.merge(m4));
        System.out.println("m3 after failed merge: " + m3);

        // Test 10: Merge with null queue reference
        System.out.println("\n----- TEST 10: Merge with null -----");
        System.out.println(m3.merge(null));

        // Test 11: Concatenate two queues into a new queue
        System.out.println("\n----- TEST 11: Concatenate -----");
        Queue c1 = new Queue(3);
        Queue c2 = new Queue(4);

        c1.insert(1);
        c1.insert(2);

        c2.insert(3);
        c2.insert(4);
        c2.insert(5);

        Queue c3 = c1.concatenate(c2);

        System.out.println("c1: " + c1);
        System.out.println("c2: " + c2);
        System.out.println("c3: " + c3);
        System.out.println("c3 size: " + c3.size());

        // Test 12: Concatenate with null queue reference
        System.out.println("\n----- TEST 12: Concatenate with null -----");
        Queue c4 = c1.concatenate(null);
        System.out.println("c4: " + c4);

        // Test 13: Create a reversed copy of the queue
        System.out.println("\n----- TEST 13: Invert -----");
        Queue inv1 = new Queue(5);
        inv1.insert(10);
        inv1.insert(20);
        inv1.insert(30);

        Queue inv2 = inv1.invert();

        System.out.println("inv1: " + inv1);
        System.out.println("inv2: " + inv2);

        // Test 14: Invert an empty queue
        System.out.println("\n----- TEST 14: Invert empty queue -----");
        Queue empty = new Queue(5);
        Queue emptyInv = empty.invert();

        System.out.println("empty: '" + empty + "'");
        System.out.println("emptyInv: '" + emptyInv + "'");

        // Test 15: Create queue with invalid capacity and verify default behavior
        System.out.println("\n----- TEST 15: Constructor with invalid capacity -----");
        Queue bad = new Queue(0);
        System.out.println("bad is empty: " + bad.isEmpty());
        System.out.println("bad size: " + bad.size());
    }
}
