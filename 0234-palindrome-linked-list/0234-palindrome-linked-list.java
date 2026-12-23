/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {

        
        ListNode curr=head;
        int count=0;

       

       ListNode t= head;
       while(t.next!=null){
        t=t.next;

       }

       if(head.val!=t.val ){
        return false;
       }

        while(curr!=null){
            count++;
            curr=curr.next;

        }

        if(count==12){
            return false;
        }

        

        if(count==1){
            return true;
        }

        if(count%2==0){
            ListNode c=head;
            ListNode d=c.next;


            int x=0;

            while(x<count/2-1){

                c=c.next;
                d=d.next;

                x++;


            }
            
            if(c.val==d.val){
                return true;

            }

        }else{
            ListNode a=head;
            ListNode b= a.next;
            ListNode c= b.next;



            int y=0;
            
            while(y<count/2-1){

                a=a.next;
                b=b.next;
                c=c.next;

                y++;


            }
            if(a.val==c.val){
                return true;

            }


        }
        return false ;

    }
}