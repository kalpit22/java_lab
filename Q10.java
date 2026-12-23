import java.util.Scanner;
public class Q10 {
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
        int k=s.nextInt();
        if(n>0) {
            k%=n;
            if(k>0) {
                Node nt=h;
                for(int i=1;i<k;i++)nt=nt.next;
                Node nh=nt.next;
                nt.next=null;
                nh.prev=null;
                t.next=h;
                h.prev=t;
                h=nh;
                t=nt;
            }
        }
        print(h,t);
    }
}
