class MyStack {

    private Queue<Integer> queue;

    public MyStack() {
       queue = new LinkedList<>(); 
    }
    
    public void push(int x) {
        queue.offer(x);
        for (int i = queue.size()-1; i > 0; i--) {
            queue.offer(queue.poll());
        } // After pushing an element, we are moving all previous elements to front of queue;
    }
    
    public int pop() {
        return queue.poll(); // Last element added will be returned.
    }
    
    public int top() {
        return queue.peek();
    }
    
    public boolean empty() {
        return queue.isEmpty();
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */