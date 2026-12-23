import java.util.Scanner;
public class Q3 {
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
        int x=s.nextInt(),p=s.nextInt();
        if(p>=0&&p<n) {
            Node c=h;
            for(int i=0;i<p;i++)c=c.next;
            Node a=new Node(x);
            a.next=c.next;
            a.prev=c;
            if(c.next!=null)c.next.prev=a;
            else t=a;
            c.next=a;
        }
        print(h,t);
    }
}
