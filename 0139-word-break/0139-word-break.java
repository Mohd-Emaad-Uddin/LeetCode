class Node {
    Node[] children;
    boolean eow;

    public Node() {
        children = new Node[26];
        for(int i=0; i<26; i++) {
            children[i] = null;
        }

        this.eow = false;
    }
}

class Solution {

    Node root;

    public Solution() {
        root = new Node();
    }

    private boolean helper(String s, int idx, Set<String> set) {
        if(idx == s.length())
            return true;

        for(int i=idx; i<s.length(); i++) {
            String sub = s.substring(idx, i+1);

            if(set.contains(sub)) {
                if(helper(s, i+1, set))
                    return true;
            }
        }

        return false;
    }

    private void insert(String word) {
        Node curr = root;

        for(int i=0; i<word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null)
                curr.children[idx] = new Node();

            curr = curr.children[idx];
        }

        curr.eow = true;
    }

    private boolean search(String word) {
        Node curr = root;

        for(int i=0; i<word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if(curr.children[idx] == null)
                return false;
            
            if(i == word.length() - 1 && curr.children[idx].eow == false)
                return false;
            
            curr = curr.children[idx];
        }

        return true;
    }

    private boolean solve(String s, int start, int[] dp) {
        if(s.length() == start)
            return true;

        if(dp[start] != -1)
            return dp[start] == 1;

        for(int i=start+1; i<=s.length(); i++) {
            String part1 = s.substring(start, i);
            String part2 = s.substring(i);

            if(search(part1) && solve(s, i, dp)) {
                dp[start] = 1;
                return true;
            }
        }

        dp[start] = 0;
        return false;
        
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        // Recursion
        // Set<String> set = new HashSet<>(wordDict);
        // return helper(s, 0, set);
        for(String str: wordDict) {
            insert(str);
        }

        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);

        return solve(s, 0, dp);
    }
}