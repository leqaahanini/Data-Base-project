package application;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SLL<T extends Comparable<T>> {
	Node<T> head;
	Node<T> tail;
	private int size;

	public boolean isEmpty() {
		return head == null;
	}

	public void clear() {
		head = tail = null;
		size = 0;
	}

	public void addFirst(T data) {
		Node<T> node = new Node<>(data);
		if (isEmpty()) {
			head = tail = node;
		} else {
			node.next = head;
			head = node;
		}
		size++;
	}

	public void addLast(T data) {
		Node<T> node = new Node<>(data);
		if (isEmpty()) {
			head = tail = node;
		} else {
			tail.next = node;
			tail = node;
		}
		size++;
	}

	public void insert(T data) {
		Node<T> node = new Node<>(data);
		if (isEmpty()) {
			head = tail = node;
		} else if (head.data.compareTo(data) >= 0) {
			addFirst(data);
		} else if (tail.data.compareTo(data) <= 0) {
			addLast(data);
		} else {
			Node<T> curr = head;
			while (curr.next != null && curr.next.data.compareTo(data) < 0) {
				curr = curr.next;
			}
			node.next = curr.next;
			curr.next = node;
		}
		size++;
	}

	public boolean removeFirst() {
		if (isEmpty()) {
			return false;
		}
		if (size == 1) {
			clear();
		} else {
			head = head.next;
		}
		size--;
		return true;
	}

	public boolean removeLast() {
		if (isEmpty()) {
			return false;
		}
		if (size == 1) {
			clear();
		} else {
			Node<T> curr = head;
			while (curr.next != tail) {
				curr = curr.next;
			}
			curr.next = null;
			tail = curr;
		}
		size--;
		return true;
	}

	public boolean remove(T data) {
		if (isEmpty()) {
			return false;
		}
		if (head.data.compareTo(data) == 0) {
			return removeFirst();
		}
		Node<T> curr = head;
		while (curr.next != null && curr.next.data.compareTo(data) != 0) {
			curr = curr.next;
		}
		if (curr.next == null) {
			return false;
		}
		if (curr.next == tail) {
			tail = curr;
		}
		curr.next = curr.next.next;
		size--;
		return true;
	}

	public void print() {
		if (isEmpty()) {
			System.out.println("The list is empty");
			return;
		}
		Node<T> curr = head;
		while (curr != null) {
			System.out.println(curr.data + " ------ ");
			curr = curr.next;
		}
	}

	public ObservableList<T> getList() {
		ObservableList<T> arr = FXCollections.observableArrayList();
		Node<T> curr = head;
		while (curr != null) {
			arr.add(curr.data);
			curr = curr.next;
		}
		return arr;
	}

	public int getSize() {
		return size;
	}

	public Node<T> Find(int index) {
		if (isEmpty()) {
			return null;
		} else if (index == 0) {
			return head;
		} else if (index == size - 1) {
			return tail;
		} else {
			Node<T> curr = head.next;
			for (int i = 1; i < index; i++) {
				curr = curr.next;
			}
			return curr;
		}
	}

	public boolean Find(T data) {
		if (isEmpty()) {
			return false;
		} else {
			Node<T> curr = head;
			while (curr != null) {
				if (curr.data.equals(data)) {
					return true;
				}
				curr = curr.next;
			}
			return false;
		}
	}

	public Node<T> FindByID(int data) {
	    if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            Customer cu = (Customer) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}
	public Node<T> FindByI(int data) {
	    if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            SaleItem cu = (SaleItem) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}

	public Node<T> FindByS(int data) {
	    if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            Sale cu = (Sale) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}

	@Override
	public String toString() {
		if (head == null) {
			return "List is empty";
		}

		String result = "";
		Node<T> current = head;

		while (current != null) {
			result += current.data;
			if (current.next != null) {
				result += ", ";
			}
			current = current.next;
		}

		return result;
	}

	public void swap() {
		if (isEmpty()) {

		} else {
			Node<T> curr = head;
			while (curr != null) {
				T data = curr.data;
				T nextdata = curr.next.data;
				curr.next.data = data;
				curr.data = nextdata;
				curr = curr.next.next;
			}
		}

	}

	private void removeEvennodes(Node head) {
		if (head == null) {
			return;
		} else if ((int) head.data % 2 == 0) {
		}
	}
	public Node<T> findByC(int data){
		if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            Category cu = (Category) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}
	public Node<T> findByP(int data){
		if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	        	Product cu = (Product) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}
	public Node<T> findByB(int data){
		if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            Brand cu = (Brand) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}
	public Node<T> findByO(int data){
		if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            ProductOffer cu = (ProductOffer) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}
	public Node<T> findByCO(int data){
		if (isEmpty()) {
	        return null;
	    } else {
	        Node<T> curr = head; 
	        while (curr != null) {
	            CategoryOffer cu = (CategoryOffer) curr.data;
	            System.out.println("/////////// " + cu.toString());
	            if (cu.getId() == data) { 
	                return curr; 
	            }
	            curr = curr.next; 
	        }
	        return null; 
	    }
	}

}