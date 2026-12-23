import java.util.Scanner;
public class Q9 {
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
        Node l=h,r=t;
        boolean ok=false;
        while(l!=null&&r!=null&&l!=r&&l.prev!=r) {
            int v=l.data+r.data;
            if(v==x) {
                System.out.println(l.data+" "+r.data);
                ok=true;
                l=l.next;
                r=r.prev;
            }
            else if(v<x)l=l.next;
            else r=r.prev;
        }
        if(!ok)System.out.println("-1");
    }
}
