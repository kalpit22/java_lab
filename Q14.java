import java.util.Scanner;
public class Q14 {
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
        int x=s.nextInt(),y=s.nextInt();
        if(h==null) {
            h=t=new Node(x);
            h.next=h;
        }
        else {
            Node a=new Node(x);
            a.next=h;
            h=a;
            t.next=h;
        }
        Node b=new Node(y);
        t.next=b;
        t=b;
        t.next=h;
        Node c=h;
        do {
            System.out.print(c.data+" ");
            c=c.next;
        }
        while(c!=h);
    }
}
