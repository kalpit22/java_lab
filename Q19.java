import java.util.Scanner;
public class Q19 {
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
        if(h!=null) {
            h.prev=t;
            t.next=h;
        }
        int x=s.nextInt();
        Node a=new Node(x);
        if(h==null) {
            h=t=a;
            a.next=a;
            a.prev=a;
        }
        else {
            a.next=h;
            a.prev=t;
            h.prev=a;
            t.next=a;
            h=a;
        }
        Node c=h;
        do {
            System.out.print(c.data+" ");
            c=c.next;
        }
        while(c!=h);
        System.out.println();
        c=h.prev;
        Node start=c;
        do {
            System.out.print(c.data+" ");
            c=c.prev;
        }
        while(c!=start);
    }
}
