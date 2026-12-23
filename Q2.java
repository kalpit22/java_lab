import java.util.Scanner;
public class Q2 {
    static class Node {
        int data;
        Node prev,next;
        Node(int d) {
            data=d;
        }
    }
    static void print(Node h,Node t)
    {
        Node c=h;
        while(c!=null)
        {
            System.out.print(c.data+" ");
            c=c.next;
        }
        System.out.println();
        c=t;
        while(c!=null)
        {
            System.out.print(c.data+" ");
            c=c.prev;
        }
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        Node h=null,t=null;
        for(int i=0;i<n;i++)
        {
            Node a=new Node(s.nextInt());
            if(h==null)
            h=t=a;
            else {
                t.next=a;
                a.prev=t;
                t=a;
            }
        }
        int x=s.nextInt(),y=s.nextInt();
        Node a=new Node(x);
        a.next=h;
        if(h!=null)
        h.prev=a;
        else
        t=a;
        h=a;
        Node b=new Node(y);
        b.prev=t;
        if(t!=null)
        t.next=b;
        else h=b;
        t=b;
        print(h,t);
    }
}
