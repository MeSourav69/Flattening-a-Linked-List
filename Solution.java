class Solution {
    Node flatten(Node root) {
        if (root == null || root.next == null) return root;
        root.next = flatten(root.next);
        return merge(root, root.next);
    }

    Node merge(Node a, Node b) {
        Node dummy = new Node(0);
        Node cur = dummy;

        while (a != null && b != null) {
            if (a.data <= b.data) {
                cur.bottom = a;
                a = a.bottom;
            } else {
                cur.bottom = b;
                b = b.bottom;
            }
            cur = cur.bottom;
        }

        cur.bottom = (a != null) ? a : b;
        return dummy.bottom;
    }
}
