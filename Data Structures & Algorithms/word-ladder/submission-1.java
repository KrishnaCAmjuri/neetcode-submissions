class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (!wordList.contains(endWord) || beginWord.equals(endWord) || wordList.isEmpty()) {
            return 0;
        }
        int n = wordList.size();
        int m = wordList.get(0).length();

        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        Map<String, Integer> wordToIntegerMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            wordToIntegerMap.put(wordList.get(i), i);
        }

        for (int i = 0; i < n; i++) { // O(n^2 * m)
            for (int j = i + 1; j < n; j++) {
                int count = 0;
                for (int k = 0; k < m; k++) { // O(m)
                    if (wordList.get(i).charAt(k) != wordList.get(j).charAt(k)) {
                        count++;
                    }
                }
                if (count == 1) {
                    adjacencyList.get(i).add(j);
                    adjacencyList.get(j).add(i);
                }
            }
        }

        Queue<Integer> bfsQueue = new LinkedList<>();
        int result = 1;
        Set<Integer> visited = new HashSet<>();

        for (int i = 0; i < m; i++) { // O(m)
            for (char c = 'a'; c <= 'z'; c++) { // O(26)
                if (c == beginWord.charAt(i)) {
                    continue;
                }
                String word = beginWord.substring(0, i) + c + beginWord.substring(i+1);
                if (wordToIntegerMap.containsKey(word) && !visited.contains(wordToIntegerMap.get(word))) {
                    int index = wordToIntegerMap.get(word);
                    bfsQueue.add(index);
                    visited.add(index);
                } // We are adding all words that are one character away from beginWord and present in wordList
            }
        }

        while (!bfsQueue.isEmpty()) { // O(n+m)
            // At each level of graph, we increment result. 
            // This is because at each level, diff between word to word is one character
            result++;
            int size = bfsQueue.size();
            for (int i = 0; i < size; i++) {
                int node = bfsQueue.poll();
                if (wordList.get(node).equals(endWord)) {
                    // Process each word and return result if found
                    return result;
                }
                for (int neighbour: adjacencyList.get(node)) {
                    // If word not found earlier, check neighbours and add them to the bfsQueue. visited is used to avoid cycle
                    if (!visited.contains(neighbour)) {
                        visited.add(neighbour);
                        bfsQueue.add(neighbour);
                    }
                }
            }
        }

        return 0;
    }
}
