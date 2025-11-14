public class List {
    public Node head;

    public List() {
        head = null;
    }// Constructor

    public static void main(String[] args) {
        List myList = new List();
        System.out.println(myList.isEmpty());
        myList.insertNode(0, 1);
        System.out.println("Data of head: " + myList.head.getData());
        myList.displayList();
        myList.insertNode(1, 2);
        myList.displayList();
        myList.insertNode(0, 3);
        myList.displayList();
        myList.insertNode(4, 4);
        myList.displayList();
        myList.insertNode(-4, 5);
        myList.displayList();
        System.out.println(myList.findNode(2).getData());
        myList.removeNode(1);
        myList.displayList();
        myList.removeNode(4);
        myList.displayList();
    }

    public boolean isEmpty() {
        return (head == null);
    }//isEmpty method

    public Node insertNode(int index, double x) {
        if (index < 0) {
            return null;
        }// If index less than 0, error
        Node newNode = new Node(x);// Create a new node

        if (index == 0) {
            newNode.setNext(head);//change the next node of new node to current head
            head = newNode;//change the head to new node
            return head;
        }
        Node tmp = head;// If index is 0, insert at the beginning (change the head)
        for (int i = 0; i < index - 1; i++) {
            if (tmp.getNext() == null) {
                return null;//If index is greater than the length of list, error
                //This happens in getNext() method so if ignore, getNext will have empty pointer error
            }
            tmp = tmp.getNext();//jump to the node before the node to insert
        }
        if (tmp != null) {
            newNode.setNext(tmp.getNext());//change the next node of new node to next node of tmp node
            tmp.setNext(newNode);//change the next node of tmp node to new node
        }//If index is in the middle, insert after the tmp node
        return null;//If tmp is null, it means index is greater than the length of list.
        //This also happens in getNext() method. Actually, this return null will never happen because
        //in the if condition, it will return null firstly.
    }

    public void displayList() {
        Node tmp = head;
        while (tmp != null) {
            System.out.print(tmp.getData());//print data of tmp node
            System.out.print(tmp.getNext() == null ? "" : " -> ");//use triple cal symbol to check need -> or not
            tmp = tmp.getNext();//jump to next node
        }
        System.out.println();//print a new line
    }

    public Node findNode(double x) {
        Node tmp = head;
        while (tmp != null) {
            if (tmp.getData() == x) {//find the data, return the node
                return tmp;//return the node
            }
            tmp = tmp.getNext();//jump to next node
        }
        return null;//if not found, return null
    }

    public Node removeNode(double x) {
        Node tmp = head;
        if (tmp == null) {
            return null;
        }//if list is empty, return null
        if (head.getData() == x) {
            Node toDel = head;
            head = head.getNext();
            return toDel;
        }
        while (tmp.getNext() != null) {
            if (tmp.getNext().getData() == x) {//find the data, remove the node
                Node temp = tmp.getNext();//save the next node of temp node
                tmp.setNext(temp.getNext());//change the next node of tmp node to next node of temp node
                return temp;//return the removed node
            }
            tmp = tmp.getNext();//jump to next node
        }
        return null;
    }
}