import java.util.*;
class DetectCycle {
    static class Node {
        int val; Node next;
        Node(int v){ val=v; }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Node[] nodes=new Node[n];
        for(int i=0;i<n;i++) nodes[i]=new Node(sc.nextInt());
        for(int i=0;i<n-1;i++) nodes[i].next=nodes[i+1];
        int pos=sc.nextInt(); // index to create cycle (-1 = no cycle)
        if(pos!=-1) nodes[n-1].next=nodes[pos];
        Node head=nodes[0];

        Node slow=head,fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){ System.out.println("Cycle Detected"); return; }
        }
        System.out.println("No Cycle");
    }
}
