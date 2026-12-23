import java.util.Scanner;
public class Q16 {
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
        if(t!=null)t.next=h;
        int x=s.nextInt();
        Node a=new Node(x);
        if(h==null) {
            h=t=a;
            a.next=a;
        }
        else if(x<=h.data) {
            a.next=h;
            h=a;
            t.next=h;
        }
        else if(x>=t.data) {
            t.next=a;
            t=a;
            t.next=h;
        }
        else {
            Node c=h;
            while(c.next!=h&&c.next.data<x)c=c.next;
            a.next=c.next;
            c.next=a;
        }
        Node c=h;
        do {
            System.out.print(c.data+" ");
            c=c.next;
        }
        while(c!=h);
    }
}
