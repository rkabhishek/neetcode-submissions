class LinkedList {

    Node head;

    public LinkedList() {

    }

    public int get(int index) {
        if (index < 0) return -1;

        Node temp = head;
        int i = 0;
        while (i < index && temp != null) {
            temp = temp.next;
            i++;
        }

        if (temp == null) {
            return -1;
        } else {
            return temp.val;
        }
    }

    public void insertHead(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;
    }

    public void insertTail(int val) {
        Node node = new Node(val);
        if (head == null) {
            head = node;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = node;
    }

    public boolean remove(int index) {
        if (index < 0 || head == null) return false;

        if (index == 0) {
            head = head.next;
            return true;
        }

        int i = 0;
        Node temp = head;

        while (i < index - 1 && temp.next != null) {
            temp = temp.next;
            i++;
        }

        if (temp.next == null) {
            return false;
        } else {
            temp.next = temp.next.next;
            return true;
        }
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> values = new ArrayList<>();
        Node temp = head;
        while (temp != null) {
            values.add(temp.val);
            temp = temp.next;
        }

        return values;
    }
}

class Node {
    int val;
    Node next;

    public Node(int val) {
        this.val = val;
        this.next = null;
    }
}