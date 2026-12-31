class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> asteroidStack = new Stack<>();
        for (int asterd: asteroids) {
            while (!asteroidStack.isEmpty() && asterd < 0 && asteroidStack.peek() > 0) {
                int diff = asterd + asteroidStack.peek();
                if (diff < 0) {
                    asteroidStack.pop();
                } else if (diff == 0) {
                    asterd = 0;
                    asteroidStack.pop();
                } else {
                    asterd = 0;
                }
            }
            if (asterd != 0) {
                asteroidStack.add(asterd);
            }
        }
        return asteroidStack.stream().mapToInt(i -> i).toArray();
    }
}