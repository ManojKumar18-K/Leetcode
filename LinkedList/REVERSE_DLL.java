#BOTH_ARE_OPTIMAL_LOGICS
#LOGIC1

import java.util.*;

class Node{
    int data;
    Node next;
    Node back;
    
    Node(int data,Node next,Node back){
        this.data=data;
        this.next=next;
        this.back=back;
    }
    Node(int data){
        this.data=data;
        this.next=null;
        this.back=null;
    }
}

public class Main{
    public static Node reversenode(Node head){
        Node curr=head;
        Node prev=head;
        int cnt=0;
        while(curr!=null){
            if(cnt==0){
                curr.back=curr.next;
                curr.next=null;
                prev=curr;
                curr=curr.back;
                cnt++;
            }
            else if(curr.next==null){
                curr.next=prev;
                curr.back=null;
                prev=curr;
                curr=curr.back;
                cnt++;
            }
            else{
                curr.back=curr.next;
                curr.next=prev;
                prev=curr;
                curr=curr.back;
                cnt++;
            }
        }
        return prev;
    }
    public static void main(String[] args){
        int[] arr={4,2,3,1};
        Node head=new Node(arr[0]);
        Node prev=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i],null,prev);
            prev.next=temp;
            prev=temp;
        }
        Node temp1=head;
        System.out.println("Original:" );
        while(temp1!=null){
            System.out.print(" "+temp1.data);
            temp1=temp1.next;
        }
        System.out.println();
        head=reversenode(head);
        Node temp=head;
        System.out.println("REVERSED:");
        while(temp!=null){
            System.out.print(" "+temp.data);
            temp=temp.next;
        }
    }
}

#LOGIC2

import java.util.*;

class Node{
    int data;
    Node next;
    Node back;
    
    Node(int data,Node next,Node back){
        this.data=data;
        this.next=next;
        this.back=back;
    }
    Node(int data){
        this.data=data;
        this.next=null;
        this.back=null;
    }
}

public class Main{
    public static Node reversenode(Node head){
        Node curr=head;
        Node prev=null;
        while(curr!=null){
            prev=curr.back;
            curr.back=curr.next;
            curr.next=prev;
            curr=curr.back;
        }
        return prev.back;
    }
    public static void main(String[] args){
        int[] arr={4,2,3,1};
        Node head=new Node(arr[0]);
        Node prev=head;
        for(int i=1;i<arr.length;i++){
            Node temp=new Node(arr[i],null,prev);
            prev.next=temp;
            prev=temp;
        }
        Node temp1=head;
        System.out.println("Original:" );
        while(temp1!=null){
            System.out.print(" "+temp1.data);
            temp1=temp1.next;
        }
        System.out.println();
        head=reversenode(head);
        Node temp=head;
        System.out.println("REVERSED:");
        while(temp!=null){
            System.out.print(" "+temp.data);
            temp=temp.next;
        }
    }
}
