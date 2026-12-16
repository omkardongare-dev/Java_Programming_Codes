// Word Break Problem
// given an input string and a dictionary of words, find out if the input string can be broken into a space-separated sequence of dictinary words.
// words[] = {i, like, sam, samsung, mobile, ice}
// key = "ilikesamsung"
// output : true

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord;

    TrieNode() {
        isEndOfWord = false;
    }
}

public class WordBreakProblem {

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

    // Search word in Trie
    public static boolean search(String key) {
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

    // Word Break function
    public static boolean wordBreak(String key) {  // O(n)

        if (key.length() == 0) {
            return true;
        }

        for (int i = 1; i <= key.length(); i++) {
            String first = key.substring(0, i);
            String second = key.substring(i);

            if (search(first) && wordBreak(second)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        String[] words = {"i", "like", "sam", "samsung", "mobile", "ice"};

        // Insert dictionary words
        for (String word : words) {
            insert(word);
        }

        String key = "ilikesamsung";

        System.out.println(wordBreak(key)); // true
    }
}
