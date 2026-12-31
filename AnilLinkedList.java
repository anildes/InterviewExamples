package amrithatest;

public class AnilLinkedList {
	
	Node head ;
	int size;
	
	public void addatstart(int data) {
		Node newNode = new Node(data);
		
		if (this.head == null)
		{
			this.head = newNode;
		} else {
			newNode.next = this.head;
			this.head = newNode;
			
		
		}
		this.size++;
		
	}
	
	public void addatend(int data) {
		Node newNode = new Node(data);
		if(this.head==null)
		{
			this.head = newNode;
			
		}
		
		Node current = this.head;
		while (current.next != null) {
			current = current.next;
		}
		current.next = newNode;
		
		this.size++;

	}
	
	public void addatpos(int data, int pos) {
		
		if (pos < 0 || pos > size) {
	        throw new IndexOutOfBoundsException(
	            "pos " + pos + " out of range for size " + size);
	    }
		
		if (pos == 0) {
			addatstart(data);
			return;
		}
		else
		if (pos == size) {
			addatend(data);
			return;
		}
		
		Node newNode = new Node(data);
		Node current = this.head;
		Node prev=null;
		int count=0;
	while (count < pos) {
        prev = current;
        current = current.next;
        count++;
	}
	
	newNode.next = current;
	prev.next = newNode;
	this.size++;
	

	}
	
	public void remove(int data, int pos) {
		Node prev = null;
		if (this.head == null) {
            return;
        }
		if (this.head.data == data) {
			this.head = this.head.next;
			size--;
			return;
		} else {
			Node current = this.head;
			while (current != null) {
				if (current.data == data) {
					prev.next = current.next;
					size--;
					return;
				}
				prev = current;
				current = current.next;

			}
		}
	};

	public void display() {
		Node current = this.head;
		while (current != null) {
			System.out.print(current.data + " " + "\n");
			current = current.next;
		}
		System.out.println();

	}
	
	

}
