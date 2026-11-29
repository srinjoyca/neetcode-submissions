/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        Node start = head;
        Node copy = new Node(head.val);

        Node returnVal = copy;
        //copy of just the next node;
        HashMap<Node, Node> hm = new HashMap<>();
        while (start != null) {
            if (start.next != null) {
                Node nextCopy = new Node(start.next.val);
                copy.next = nextCopy;
            }
                hm.put(start,copy);
            
                copy = copy.next;
                start = start.next;
            
        }
        start = head;
        copy = returnVal;
        while (start != null) {
            copy = hm.get(start);
            copy.random = hm.get(start.random);
            copy = copy.next;
            start = start.next;
        }
        return returnVal;
       
    }
}
