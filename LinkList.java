class Node {
    int data;
    Node next;

    Node(int a) {
        this.data = a;
        this.next = null;
    }
}

class LinkList {
    Node head;
    Node tail;

    void addToFront(int a) {
        Node newNode = new Node(a);
        newNode.next = head;
        head = newNode;
        if (tail == null) {
            tail = newNode; 
        }
    }

    int getFrontItem() {
        if (head == null) {
            System.out.println("List is empty");
            return -1;
        }
        return head.data;
    }

    void removeFrontItem() {
        if (head != null) {
            head = head.next;
            if (head == null) {
                tail = null; 
            }
        }
    }

    void addToBack(int x) {
        Node newNode = new Node(x);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
    }

    int getBackItem() {
        if (tail == null) {
            System.out.println("List is empty");
            return -1;
        }
        return tail.data;
    }

    void removeBackItem() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            tail = null;
            return;
        }
        Node current = head;
        while (current.next != tail) {
            current = current.next;
        }
        current.next = null;
        tail = current;
    }

    boolean find(int key) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }

    void remove(int key) {
        if (head == null) return;
        if (head.data == key) {
            removeFrontItem();
            return;
        }
        Node prev = head;
        Node cur = head.next;
        while (cur != null) {
            if (cur.data == key) {
                prev.next = cur.next;
                if (cur == tail) {
                    tail = prev;
                }
                return;
            }
            prev = cur;
            cur = cur.next;
        }
        System.out.println("Key is not present");
    }

    boolean isListEmpty() {
        return head == null;
    }

    void addKeyBeforeNode(int key, int target) {
        if (head == null) return;
        if (head.data == target) {
            addToFront(key);
            return;
        }
        Node prev = head;
        Node curr = head.next;
        while (curr != null) {
            if (curr.data == target) {
                Node newNode = new Node(key);
                prev.next = newNode;
                newNode.next = curr;
                return;
            }
            prev = curr;
            curr = curr.next;
        }
        System.out.println("Target not found");
    }

    void addKeyAfterNode(int key, int target) {
        Node curr = head;
        while (curr != null) {
            if (curr.data == target) {
                Node newNode = new Node(key);
                newNode.next = curr.next;
                curr.next = newNode;
                if (curr == tail) {
                    tail = newNode;
                }
                return;
            }
            curr = curr.next;
        }
        System.out.println("Target not found");
    }

    void printAll() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
	int get(int index) {
    Node temp = head;
    int count = 0;
    while (temp != null) {
        if (count == index) return temp.data;
        temp = temp.next;
        count++;
    }
    System.out.println("Index out of bounds");
    return -1;
}

	void insertAt(int index, int data) {
		Node newNode = new Node(data);
    
		if (index == 0) {
			newNode.next = head;
			head = newNode;
			if (tail == null) tail = newNode;
				return;
		}
		Node temp = head;
		int count = 0;
		while (temp != null && count < index - 1) {
			temp = temp.next;
			count++;
		}
		if (temp == null) {
			System.out.println("Index out of bounds");
			return;
		}
		newNode.next = temp.next;
		temp.next = newNode;
		if (newNode.next == null) tail = newNode;
	}

	void removeFrom(int index) {
		if (head == null) {
			System.out.println("List is empty");
			return;
		}
    
		if (index == 0) {
			head = head.next;
			if (head == null) tail = null;
			return;
		}
		Node temp = head;
		int count = 0;
		while (temp != null && count < index - 1) {
			temp = temp.next;
			count++;
		}
		if (temp == null || temp.next == null) {
			System.out.println("Index out of bounds");
			return;
		}
		temp.next = temp.next.next;
		if (temp.next == null) tail = temp;
	}
	int getSize(){
		Node temp=head;
		int size=0;
		while(temp!=null){
			temp=temp.next;
			size++;
			
		}
		return size;
	}
	void reverse() {
        Node prev = null;
        Node current = head;
        Node next = null;
        tail = head; 

        while (current != null) {
            next = current.next;   
            current.next = prev;   
            prev = current;        
            current = next;        
        }
        head = prev; 
    }

	

    public static void main(String[] args) {
        LinkList list = new LinkList();

        System.out.println("Adding to front: 10, 20");
        list.addToFront(10);
        list.addToFront(20);
        list.printAll(); // 20 10

        System.out.println("Adding to back: 30, 40");
        list.addToBack(30);
        list.addToBack(40);
        list.printAll(); // 20 10 30 40

        System.out.println("Front item: " + list.getFrontItem()); // 20
        System.out.println("Back item: " + list.getBackItem());   // 40

        System.out.println("Remove front item");
        list.removeFrontItem();
        list.printAll(); // 10 30 40

        System.out.println("Remove back item");
        list.removeBackItem();
        list.printAll(); // 10 30

        System.out.println("Find 30: " + list.find(30)); // true
        System.out.println("Find 40: " + list.find(40)); // false

        System.out.println("Remove 30");
        list.remove(30);
        list.printAll(); // 10

        System.out.println("Is list empty? " + list.isListEmpty()); // false

        System.out.println("Add to back: 50, 60, 70");
        list.addToBack(50);
        list.addToBack(60);
        list.addToBack(70);
        list.printAll(); // 10 50 60 70

        System.out.println("Add 55 before 60");
        list.addKeyBeforeNode(55, 60);
        list.printAll(); // 10 50 55 60 70

        System.out.println("Add 65 after 60");
        list.addKeyAfterNode(65, 60);
        list.printAll(); // 10 50 55 60 65 70

        System.out.println("Remove 10");
        list.remove(10);
        list.printAll(); // 50 55 60 65 70

        System.out.println("Remove 100 (not in list)");
        list.remove(100);

        System.out.println("Is list empty? " + list.isListEmpty()); 

        System.out.println("Clear list");
        while (!list.isListEmpty()) {
            list.removeFrontItem();
        }
        list.printAll(); 
        System.out.println("Is list empty? " + list.isListEmpty()); 
		
        System.out.println("Get value at index 2: " + list.get(2)); // 30

        
        System.out.println("Insert 99 at index 2");
        list.insertAt(2, 99);
        list.printAll(); // 20 10 99 30 40

        
        System.out.println("Remove node at index 1");
        list.removeFrom(1);
        list.printAll(); // 20 99 30 40

        
        System.out.println("Remove node at index 3");
        list.removeFrom(3);
        list.printAll(); // 20 99 30

        
        System.out.println("Insert 77 at index 0");
        list.insertAt(0, 77);
        list.printAll(); // 77 20 99 30

        
        System.out.println("Get value at index 10: " + list.get(10)); // Index out of bounds

        
        System.out.println("Insert 88 at index 10");
        list.insertAt(10, 88); // Index out of bounds

        
        System.out.println("Remove node at index 10");
        list.removeFrom(10); // Index out of bounds
		
		
		System.out.println("size of the list"+ list.getSize());
		list.printAll();
		list.reverse();
		list.printAll();
    }
}