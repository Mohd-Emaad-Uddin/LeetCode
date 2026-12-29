class Node {
    Node[] children;
    boolean isEnd;

    public Node() {
        children = new Node[26];
        for(int i=0; i<26; i++) {
            children[i] = null;
        }

        this.isEnd = false;
    }
}

class Trie {

    Node root;

    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        Node curr = root;
        int m = word.length();
        for(int i=0; i<m; i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null)
                curr.children[idx] = new Node();
            
            curr = curr.children[idx];
        }

        curr.isEnd = true;
    }
    
    public boolean search(String word) {
        Node curr = root;
        int m = word.length();
        for(int i=0; i<m; i++) {
            int idx = word.charAt(i) - 'a';
            if(curr.children[idx] == null)
                return false;
            
            curr = curr.children[idx];
            if(i == m-1 && !curr.isEnd)
                return false;
        }

        return true;
    }
    
    public boolean startsWith(String prefix) {
        Node curr = root;
        int m = prefix.length();
        for(int i=0; i<m; i++) {
            int idx = prefix.charAt(i) - 'a';
            if(curr.children[idx] == null)
                return false;
            
            curr = curr.children[idx];
        }

        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */