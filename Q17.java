import java.util.Scanner;
public class Q17 {
    static class Node {
        int data;
        Node next;
        Node(int d) {
            data=d;
        }
    }
    static void print(Node h) {
        Node c=h;
        do {
            System.out.print(c.data+" ");
            c=c.next;
        }
        while(c!=h);
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        Node h=null,t=null;
        for(int i=0;i<n;i++) {
            Node a=new Node(s.nextInt());
            if(h==null)h=t=a;
            else {
                t.next=a;
                t=a;
            }
        }
        t.next=h;
        Node slow=h,fast=h;
        while(fast.next!=h&&fast.next.next!=h) {
            slow=slow.next;
            fast=fast.next.next;
        }
        if(fast.next.next==h)fast=fast.next;
        Node h2=slow.next;
        slow.next=h;
        fast.next=h2;
        print(h);
        print(h2);
    }
}
