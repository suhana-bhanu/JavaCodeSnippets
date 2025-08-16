import java.util.*;
class ReverseLL {
    static class Node {
        int val; Node next;
        Node(int v){ val=v; }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Node head=null,tail=null;
        for(int i=0;i<n;i++){
            Node node=new Node(sc.nextInt());
            if(head==null) head=node;
            else tail.next=node;
            tail=node;
        }
        Node prev=null,curr=head;
        while(curr!=null){
            Node next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        Node newHead=prev;
        while(newHead!=null){
            System.out.print(newHead.val+" ");
            newHead=newHead.next;
        }
    }
}
