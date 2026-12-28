package LinkedLists;

/*
Problem statement
Given the head of a singly linked list, remove the nth node from the end of the list and return its head.
Example 1
Input: head = [1,2,3,4,5], n = 2
                     |
Output: [1,2,3,5]
- The number of nodes in the list is size.
- 1 ≤ size ≤ 30.
- 0 ≤ Node.val ≤ 100.
- 1 ≤ n ≤ size.
* */
import LinkedLists.Single.Node;
public class RemoveNthFromEnd {

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        head.next.next.next.next = new Node(5);

        head = removeNthFromEnd(head, 2);

        while(head != null) {
            System.out.println(head.data);
            head = head.next;
        }
    }
    public static Node removeNthFromEnd(Node head, int n) {
        Node sentinel = new Node(-1);
        sentinel.next = head;
        Node slow = sentinel;
        Node fast = sentinel;

        //Move fast n times [] -> 1, [2], 3, 4, 5
        for(int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while(fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;

        return sentinel.next;
    }

}
