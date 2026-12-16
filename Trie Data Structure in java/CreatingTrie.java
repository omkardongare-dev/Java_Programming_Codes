// Create a Trie in java

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26]; // for a-z
    boolean isEndOfWord;

    TrieNode() {
        isEndOfWord = false;
        for (int i = 0; i < 26; i++) {
            children[i] = null;
        }
    }
}

public class CreatingTrie {

    static TrieNode root;

    // Create Trie
    public static void createTrie() {
        root = new TrieNode();
    }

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

        createTrie();

        insert("cat");
        insert("cap");
        insert("bat");

        System.out.println("Trie created and words inserted successfully");
    }
}
