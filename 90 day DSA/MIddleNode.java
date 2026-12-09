class Solution {
    public ListNode middleNode(ListNode head) {

        int count = 0;
        ListNode temp = head;

        // Count nodes
        while(temp != null) {
            count++;
            temp = temp.next;
        }

        // Reset temp
        temp = head;

        // middle node
        for(int i = 0; i < count / 2; i++) {
            temp = temp.next;
        }

        return temp;
    }
}
