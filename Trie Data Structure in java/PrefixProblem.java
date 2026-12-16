// Prefix Problem in trie
// find the shortest unique prefix for every word in a given list.
// assume no word is prefix of another.
// arr[] = {"zebra", "dog", "duck", "dove"}
// ans = {"z", "dog, "du", "dov"}

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    int freq; // number of words passing through this node

    TrieNode() {
        freq = 0;
    }
}

public class PrefixProblem {     // O(L)   longest word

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
            curr.freq++;
        }
    }

    // Find shortest unique prefix
    public static void findPrefix(String word) {
        TrieNode curr = root;
        String prefix = "";

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            curr = curr.children[idx];
            prefix += word.charAt(i);

            if (curr.freq == 1) {
                System.out.println(prefix);
                return;
            }
        }
    }

    public static void main(String[] args) {

        String[] arr = {"zebra", "dog", "duck", "dove"};

        // Insert all words
        for (String word : arr) {
            insert(word);
        }

        // Print shortest unique prefix
        for (String word : arr) {
            findPrefix(word);
        }
    }
}
