// Start With Problem
// create a function boolean startWith(String prefix) for a trie.
// return true if there is a previously inserted string word that has the prefix otherwise.
// words[] = {"apple", "app", "mango", "man", "women"}

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;

    TrieNode() {
        isEndOfWord = false;
    }
}

public class StartWithProblem {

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

    // startsWith function
    public static boolean startsWith(String prefix) {
        TrieNode curr = root;

        for (int i = 0; i < prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    public static void main(String[] args) {

        String[] words = {"apple", "app", "mango", "man", "women"};

        // Insert words into Trie
        for (String word : words) {
            insert(word);
        }

        System.out.println(startsWith("app")); // true
        System.out.println(startsWith("man")); // true
        System.out.println(startsWith("wo"));  // true
        System.out.println(startsWith("cat")); // false
    }
}
