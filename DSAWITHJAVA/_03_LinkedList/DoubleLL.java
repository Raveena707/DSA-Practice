package _03_LinkedList;


// class Node
class Node

{
        Node prev;
        int data;
        
        Node next;// reference variable or by default it is null
        

        Node(int data){
                this.data=data;
        }

}
class CustomLinkedList{
        private Node head;
        private Node tail;

         public void addFirst(int data){
                 Node newNode=new Node(data);
                if(head==null){
                        head=newNode;
                        tail=newNode;
                }
                else{
                       head.prev=newNode;
                       newNode.next=head;
                       head=head.prev;
                }

        }

        public void addLast(int data){

                Node newNode=new Node(data);
                if(head==null){
                        head=newNode;
                        tail=newNode;
                }
                else{
                        tail.next=newNode;
                        tail=tail.next;
                }

        }
       
        public void addMid(int data,int beforeKey){
                Node newNode=new Node(data);

                if(head==null){
                        return;
                }

                Node cn=head;
                while(cn!=null && cn.data!= beforeKey){
                        cn=cn.next;
                }
                if(cn==null){
                        return;
                }


                if(cn.next==null){
                        addLast(data);
                        return;
                }
                newNode.next=cn.next;
                cn.next=newNode;
                newNode.prev=cn;
                cn.next.prev=newNode;


                

        }
        
        public void printList(){

                if(head==null){
                        System.out.println("List is empty");
                }

                Node currentNode=head;
                System.out.println("List is:");
                while(currentNode!=null){
                        System.out.print(currentNode.data);
                        if(currentNode.next!=null){
                                System.out.print("->");
                        }
                        currentNode=currentNode.next;
                }
                System.out.println();

        }

        void deleteFromFirst(){
                if(head==null){
                        System.out.println("List is empty");
                }
                if(head.next==null){
                        head=null;
                        tail=null;
                        return;
                }
                else{
                       Node cn=head;
                       head=head.next;
                       head.prev=null;
                       cn.next=null;
                }
                
        }

        void deleteFromLast(){
                 if(head==null){
                        return;
                }
                if(head.next==null){
                        head=null;
                        tail=null;
                        return;
                }

                Node cn=head;
                while(cn.next.next!=null){
                        cn=cn.next;// incrementing the cn to next node until we reach the second last node
                        
                }
                cn.next=null;
                tail=cn;

        }

        void deleteFromMid(int dataToDelete) {
        if (head == null) {
            return;
        }

        // first node delete
        if (head.data == dataToDelete) {

            Node temp = head;

            head = head.next;

            if (head == null) {
                tail = null;
            }

            temp.next = null;
            return;
        }

        Node cn = head;

        while (cn.next != null &&
                cn.next.data != dataToDelete) {
            cn = cn.next;
        }

        // value not found
        if (cn.next == null) {
            return;
        }

        Node temp = cn.next;

        cn.next = temp.next;

        // last node deleted
        if (temp == tail) {
            tail = cn;
        }

        temp.next = null;
    }



        }




public class DoubleLL {
        public static void main(String[] args){
                CustomLinkedList ll=new CustomLinkedList();
                ll.addLast(100);
                ll.addLast(130);
                ll.addLast(140);
                ll.addLast(160);
                ll.addLast(400);
                ll.addMid(1789,160);
                ll.addFirst(789); 
                ll.printList();


        }
        
}




