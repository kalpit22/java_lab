import java.util.Scanner;
public class Q15 {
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
        if(h!=null) {
            Node c=h,p=t;
            do {
                if(c.data==x) {
                    if(c==h)h=c.next;
                    if(c==p)h=t=null;
                    else p.next=c.next;
                    if(c==t)t=p;
                    break;
                }
                p=c;
                c=c.next;
            }
            while(c!=h);
            if(t!=null)t.next=h;
        }
        if(h==null)System.out.println("Empty");
        else {
            Node c=h;
            do {
                System.out.print(c.data+" ");
                c=c.next;
            }
            while(c!=h);
        }
    }
}
