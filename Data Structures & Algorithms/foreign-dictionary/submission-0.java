class Solution {
    public String foreignDictionary(String[] words) {
      Map<Character, Set<Character>> adjMap = new HashMap<>();
        Map<Character, Integer> indegreeMap = new HashMap<>();
        for (String word: words) {
            for (char c: word.toCharArray()) {
                adjMap.putIfAbsent(c, new HashSet<>());
                indegreeMap.putIfAbsent(c, 0);
            }
        }
        for (int i = 0; i < words.length - 1; i++) { // We compare adjacent words
            String w1 = words[i], w2 = words[i+1];
            int minLength = Math.min(w1.length(), w2.length());
            if (w1.length() > w2.length() && w1.substring(0, minLength).equals(w2.substring(0, minLength))) {
                return ""; // This means there's an issue with sorting order
            }
            for (int j = 0; j < minLength; j++) {
                if (w1.charAt(j) != w2.charAt(j)) {
                    if (!adjMap.get(w1.charAt(j)).contains(w2.charAt(j))) {
                        adjMap.get(w1.charAt(j)).add(w2.charAt(j)); // This puts characters that come after the key into adjacent list
                        indegreeMap.put(w2.charAt(j), indegreeMap.get(w2.charAt(j))+1); // Incrementing indegree of characters that come after other characters
                    }
                    break;
                }
            }
        }
        Queue<Character> bfsQueue = new LinkedList<>();
        for (char c: indegreeMap.keySet()) {
            if (indegreeMap.get(c) == 0) {
                // This puts the character that has zero in-degree. This means it's the first character in alien language
                bfsQueue.offer(c);
            }
        }
        StringBuilder resultBuilder = new StringBuilder();
        while (!bfsQueue.isEmpty()) {
            // Kahn's algorithm or leaf pruning
            char curr = bfsQueue.poll();
            resultBuilder.append(curr);
            for (char neighbour: adjMap.get(curr)) {
                indegreeMap.put(neighbour, indegreeMap.get(neighbour)-1); // Decrement it by 1
                if (indegreeMap.get(neighbour) == 0) {
                    bfsQueue.offer(neighbour); // This way characters gets added in order.
                }
            }
        }
        if (resultBuilder.length() != indegreeMap.size()) {
            // This means all characters that we found from word are not present in resultBuilder
            // What this means is that - There's a cycle present
            return "";
        }
        return resultBuilder.toString();
    }
}
