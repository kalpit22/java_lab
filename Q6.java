import java.util.Scanner;
public class Q6 {
    static class Node {
        int data;
        Node prev,next;
        Node(int d) {
            data=d;
        }
    }
    static void print(Node h,Node t) {
        Node c=h;
        while(c!=null) {
            System.out.print(c.data+" ");
            c=c.next;
        }
        System.out.println();
        c=t;
        while(c!=null) {
            System.out.print(c.data+" ");
            c=c.prev;
        }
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
                a.prev=t;
                t=a;
            }
        }
        int x=s.nextInt();
        Node c=h;
        while(c!=null) {
            Node z=c.next;
            if(c.data==x) {
                if(c.prev==null)h=c.next;
                else c.prev.next=c.next;
                if(c.next==null)t=c.prev;
                else c.next.prev=c.prev;
            }
            c=z;
        }
        if(h==null)System.out.println("Empty");
        else print(h,t);
    }
}
