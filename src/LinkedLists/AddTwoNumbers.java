package LinkedLists;

/*
* Problem
You are given two non-empty linked lists representing two non-negative integers.

The digits are stored in reverse order, and each node contains a single digit.

Add the two numbers and return their sum as a linked list, also in reverse order.
* */
import LinkedLists.Single.Node;
public class AddTwoNumbers {


    /* 1
    * 348
    *  42
    * */
    public static void main(String[] args) {


        Node n = new Node(6);
        n.next = new Node(4);
        n.next.next = new Node(8);

        Node m = new Node(4);
        m.next = new Node(2);
        m.next.next = new Node(8);

        Node.printList(addTwoNumbers(n, m));

    }
    public static Node addTwoNumbers(Node l1, Node l2) {
        Node resultList = new Node(-1);
        Node aux = resultList;
        int digit, carry = 0, sum;

        while(l1 != null || l2 != null) {

            if(l1 == null) {
                sum = l2.data + carry;
            } else if (l2 == null) {
                sum = l1.data + carry;
            } else {
                sum = l1.data + l2.data + carry;
            }

            digit = sum % 10;

            aux.next = new Node(digit);
            aux = aux.next;

            carry = sum / 10;
            if(l1 != null)
                l1 = l1.next;
            if(l2 != null)
                l2 = l2.next;
        }
        if(carry != 0) {
            aux.next = new Node(carry);
        }
        return resultList.next;
    }
}
