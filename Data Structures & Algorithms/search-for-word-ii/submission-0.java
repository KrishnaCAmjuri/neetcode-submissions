class Solution {
    public class TrieNode {
        /* Character that maps to TrieNode */
        HashMap<Character, TrieNode> children = new HashMap<>();
        /* endOfWord to imply that we reached end of word */
        boolean endOfWord = false;
    }

    public List<String> findWords(char[][] board, String[] words) {
        Set<String> result = new HashSet<>();
        if (board.length == 0) {
            return new ArrayList<>(result);
        }

        TrieNode root = new TrieNode();
        for (String each: words) {
            insert(root, each);
        }

        boolean[][] visit = new boolean[board.length][board[0].length];

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[r].length; c++) {
                dfsToFindWordInGrid(board, root, r, c, "", visit, result);
            }
        }

        return new ArrayList<>(result);
    }

    private void insert(TrieNode root, String word) {
        TrieNode current = root;
        for (Character c: word.toCharArray()) {
            current.children.putIfAbsent(c, new TrieNode());
            current = current.children.get(c);
        }
        current.endOfWord = true;
    }

    private void dfsToFindWordInGrid(
            char[][] board,
            TrieNode node,
            int r,
            int c,
            String currentWord,
            boolean[][] visited,
            Set<String> result) {
        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length
                || visited[r][c] || node.children.get(board[r][c]) == null) {
            return;
        }

        visited[r][c] = true;

        node = node.children.get(board[r][c]);
        currentWord += board[r][c];
        if (node.endOfWord) {
            result.add(currentWord);
        }

        dfsToFindWordInGrid(board, node, r+1, c, currentWord, visited, result);
        dfsToFindWordInGrid(board, node, r, c+1, currentWord, visited, result);
        dfsToFindWordInGrid(board, node, r-1, c, currentWord, visited, result);
        dfsToFindWordInGrid(board, node, r, c-1, currentWord, visited, result);

        visited[r][c] = false;
    }
}
