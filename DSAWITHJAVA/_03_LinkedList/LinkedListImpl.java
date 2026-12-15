package _03_LinkedList;
// class Node
class Node
{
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
                        newNode.next=head;
                        head=newNode;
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

                Node temp=head;
                while(temp.data!= beforeKey){
                        temp=temp.next;
                }
                newNode.next=temp.next;
                temp.next=newNode;
                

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
                        Node temp=head;
                        head=head.next;
                        temp.next=null;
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




public class LinkedListImpl {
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
