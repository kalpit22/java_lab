import java.util.Scanner;
public class Q7 {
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
        Node c=h;
        while(c!=null&&c.next!=null) {
            if(c.data==c.next.data) {
                c.next=c.next.next;
                if(c.next==null)t=c;
                else c.next.prev=c;
            }
            else c=c.next;
        }
        print(h,t);
    }
}
