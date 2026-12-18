public class Checks {
    public static void main(String[] args) {
        Queue queue = new Queue(4);
        assert queue.remove() == Integer.MIN_VALUE;
        queue.insert(1);
        queue.insert(2);
        queue.remove();
        queue.insert(3);
        assert queue.merge(queue);
        assert queue.toString().equals("2 3 2 3");
        assert !queue.insert(4);
        assert !queue.merge(queue);
        Queue copy = queue.invert().invert();
        assert copy.equals(queue);
        assert copy.hashCode() == queue.hashCode();
        assert queue.concatenate(copy).size() == 8;
        System.out.println("Checks passed.");
    }
}
