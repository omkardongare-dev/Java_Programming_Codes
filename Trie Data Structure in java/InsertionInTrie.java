// Insertion in Trie in java

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;

    TrieNode() {
        isEndOfWord = false;
    }
}

public class InsertionInTrie {

    static TrieNode root = new TrieNode();

    // Insert word into Trie
    public static void insert(String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.isEndOfWord = true;
    }

    public static void main(String[] args) {

        String[] words = {"the", "a", "there", "their", "any", "three"};

        // Insert all words
        for (String word : words) {
            insert(word);
        }

        System.out.println("Words inserted into Trie successfully");
    }
}
