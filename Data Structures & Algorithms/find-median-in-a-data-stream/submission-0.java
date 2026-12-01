class MedianFinder {

    public MedianFinder() {
        //largeheap.offer(Integer.MAX_VALUE);
        //smallheap.offer(Integer.MIN_VALUE);
    }
    
    PriorityQueue<Integer> largeheap = new PriorityQueue<Integer>((a, b) -> a - b);
    PriorityQueue<Integer> smallheap = new PriorityQueue<Integer>((a, b) -> b - a);

    public void addNum(int num) {
        if (largeheap.size() == 0) {
            largeheap.offer(num);
            return;
        }
        if (smallheap.size() > 0 && smallheap.peek() >= num) {
            smallheap.offer(num);
        } else {
            largeheap.offer(num);
        }
        int diff = Math.abs(largeheap.size() - smallheap.size());
        if (diff > 1) {
            if (largeheap.size() > smallheap.size()) {
                smallheap.offer(largeheap.poll());
            } else {
                largeheap.offer(smallheap.poll());
            }
        }
    }
    
    public double findMedian() {
        if ((largeheap.size() + smallheap.size()) % 2 == 0) {
            return (double) (largeheap.peek() + smallheap.peek()) / 2;
        } else {
            if (largeheap.size() > smallheap.size()) {
                return largeheap.peek();
            } else {
                return smallheap.peek();
            }
        }
    }
}
