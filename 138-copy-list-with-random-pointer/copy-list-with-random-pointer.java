class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // Map to store <Original Node, Cloned Node>
        Map<Node, Node> map = new HashMap<>();

        // Pass 1: Create a copy of every node and store it in the map
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // Pass 2: Assign next and random pointers for the cloned nodes
        curr = head;
        while (curr != null) {
            Node copy = map.get(curr);
            copy.next = map.get(curr.next);       // If curr.next is null, map.get(null) returns null
            copy.random = map.get(curr.random);   // Same for curr.random
            curr = curr.next;
        }

        return map.get(head);
    }
}
