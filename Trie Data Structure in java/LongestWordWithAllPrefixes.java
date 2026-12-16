// Longest Word With All Prefixes
// find the longest string in words such that every prefix of it is also in word.
// words = {"a", "banana", "app", "appl", "ap", "apply", "apple"}
// ans = "apple"

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;
}

public class LongestWordWithAllPrefixes {

    static TrieNode root = new TrieNode();
    static String ans = "";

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

    // Check if all prefixes exist
    public static boolean hasAllPrefixes(String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            curr = curr.children[idx];

            if (curr == null || !curr.isEndOfWord) {
                return false;
            }
        }
        return true;
    }

    public static String longestWord(String[] words) {

        // Insert all words
        for (String word : words) {
            insert(word);
        }

        // Check each word
        for (String word : words) {
            if (hasAllPrefixes(word)) {
                if (word.length() > ans.length() ||
                        (word.length() == ans.length() && word.compareTo(ans) < 0)) {
                    ans = word;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        String[] words = {
                "a", "banana", "app", "appl", "ap", "apply", "apple"
        };

        System.out.println(longestWord(words));
    }
}
