// Count Unique Substrings
// given a string of length n of lowercase alphabet character, we need to count total number of distinct substring of this string.
// str = "ababa"      ans = 10

import java.util.*;

class TrieNode {
    TrieNode[] children = new TrieNode[26];
}

public class CountUniqueSubstrings {

    static TrieNode root = new TrieNode();
    static int count = 0;

    // Insert suffix into Trie
    public static void insert(String word) {
        TrieNode curr = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
                count++; // new node = new unique substring
            }
            curr = curr.children[idx];
        }
    }

    public static int countUniqueSubstrings(String str) {
        // insert all suffixes
        for (int i = 0; i < str.length(); i++) {
            insert(str.substring(i));
        }
        return count + 1; // +1 for empty substring
    }

    public static void main(String[] args) {
        String str = "ababa";
        System.out.println(countUniqueSubstrings(str));
    }
}
