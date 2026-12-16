// Searching In Trie
// key = "three"  key = "thor"

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;

    TrieNode() {
        isEndOfWord = false;
    }
}

public class SearchingInTrie {

    static TrieNode root = new TrieNode();

    // Insert word into Trie
    public static void insert(String word) {  // O(n)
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

    // Search word in Trie
    static boolean search(String key) {
        TrieNode curr = root;

        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return curr.isEndOfWord;
    }

    public static void main(String[] args) {

        String[] words = { "the", "a", "there", "their", "any" };

        // Insert words
        for (String word : words) {
            insert(word);
        }

        System.out.println(search("three")); // false
        System.out.println(search("thor")); // false
        System.out.println(search("there")); // true
    }
}
