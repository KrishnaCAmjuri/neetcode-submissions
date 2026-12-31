// This TrieNode doesn't contain value. It only contains information whether currentNode is end of any word or not. It has children in the form of HashMap for easier retrieval.
public class TrieNode {
    /* Character that maps to TrieNode */
    HashMap<Character, TrieNode> children = new HashMap<>();
    /* endOfWord to imply that we reached end of word */
    boolean endOfWord = false;
}

public class WordDictionary {
    // Can use Trie for this
    // If '.' character is encountered when searching, this means check whether children nodes exist for the current node. If yes, check the next character for all child nodes.

    TrieNode rootTrieNode;

    public WordDictionary() {
        this.rootTrieNode = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = rootTrieNode;
        for (Character c: word.toCharArray()) {
            current.children.putIfAbsent(c, new TrieNode());
            current = current.children.get(c);
        }
        current.endOfWord = true;
    }

    public boolean search(String word) {
        return dfsSearch(rootTrieNode, word, 0);
    }

    private boolean dfsSearch(TrieNode root, String word, int index) {
        TrieNode current = root;
        while (index < word.length()) {
            char currentCharacter = word.charAt(index);
            if (currentCharacter == '.') {
                    for (TrieNode each: current.children.values()) {
                        if (each != null && dfsSearch(each, word, index+1)) {
                            return true;
                        }
                    }
                    return false;
            } else {
                current = current.children.get(currentCharacter);
                if (current == null) {
                    return false;
                }
            }
            index += 1;
        }
        return current.endOfWord;
    }
}
