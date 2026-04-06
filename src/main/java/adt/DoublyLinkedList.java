package adt;


import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Comparator;

public class DoublyLinkedList<T extends Comparable<T>> implements DoublyLinkedInterface<T>, Serializable {//ADD A BINARY SEARCH FOR FILTERING, SORT LIST FROM START WITH 

    private Node headNode;
    private Node tailNode;
    private int numberOfEntries;
    private static final long serialVersionUID = 1L;

    // Inner class Node must also be Serializable
    private class Node implements Serializable {
        private static final long serialVersionUID = 1L;

        private T data;
        private Node next;
        private Node prev;

        private Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }

        private Node(T data, Node next) {
            this.data = data;
            this.next = next;
            this.prev = null;
        }

        private Node(T data, Node next, Node prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }

    @Override
    public boolean add(T newEntry) {//DONE
        Node newNode = new Node(newEntry); // Create the new node

        if (isEmpty()) {
            headNode = newNode;
            tailNode = newNode;
        } else {
            tailNode.next = newNode;
            newNode.prev = tailNode;
            tailNode = newNode;
        }

        numberOfEntries++;
        sort();
        return true;
    }

    @Override
    public boolean update(T updatedObject) {
        if (isEmpty()) {
            return false;
        }

        int targetId = getIdFromEntity(updatedObject);
        Node current = headNode;

        // Traverse the list to find the node with the matching ID
        while (current != null) {
            int currentId = getIdFromEntity(current.data);
            if (currentId == targetId) {
                // Found the node, update its data
                current.data = updatedObject;
                return true;
            }
            current = current.next;
        }

        return false; // Node with matching ID not found
    }

    @Override
    public boolean remove(Integer id) { //DONE
        if (isEmpty()) {
            return false; // List is empty, nothing to remove
        }

        Node current = headNode; // Start from the first node

        // Traverse the list to find the node with the specified id
        while (current != null) {
            int currentId = getIdFromEntity(current.data); // Use a helper method to get the ID
            if (currentId == id) { // Check if the current object's id matches
                // If the node to be removed is the first node
                if (current == headNode) {
                    headNode = current.next; // Update the head to the next node
                    if (headNode != null) {
                        headNode.prev = null; // Update the previous pointer of the new head
                    }
                } else if (current == tailNode) {
                    // If the node to be removed is the last node
                    tailNode = current.prev;
                    if (tailNode != null) {
                        tailNode.next = null;
                    }
                } else {
                    // Bypass the node to be removed
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                }
                numberOfEntries--;
                sort(); // Sort only after successful removal
                return true; // Node removed
            }
            current = current.next; // Move to the next node
        }

        return false; // Return false if the node with the specified id was not found
    }

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public void sort() {
        if (isEmpty()) {
            return;
        }

        // Bubble sort implementation
        boolean swapped;
        do {
            swapped = false;
            Node current = headNode;
            while (current != null && current.next != null) {
                if (current.data.compareTo(current.next.data) > 0) {
                    // Swap data
                    T temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
    
    
    //might not be used - temporary used by interview 
    //not overiding; Allow custom sorting logic (bubble sort)
    public void sort(Comparator<T> comparator) { 
        if (isEmpty()) {
            return;
        }

        // Bubble sort implementation
        boolean swapped;
        do {
            swapped = false;
            Node current = headNode;
            while (current != null && current.next != null) {
                if (comparator.compare(current.data, current.next.data) > 0) {
                    // Swap data
                    T temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        } while (swapped);
    }
    
    
    @Override
    public String displayAll() {
        String outputStr = "";

        Node current = headNode;
        while (current != null) {
            outputStr += current.data.toString();
            current = current.next;
        }

        return outputStr;
    }

    @Override
    public int binarySearch(Integer id) {
        if (isEmpty()) {
            return -1; // List is empty, nothing to search
        }

        int left = 0; //First node in list
        int right = numberOfEntries - 1; //Last node in list

        while (left <= right) {  //Stop when index left exceed last node index
            int mid = left + (right - left) / 2; // Calculate mid index
            Node current = getNode(mid); // Get the node at the mid index
            int currentId = getIdFromEntity(current.data); // Get the ID of the current node

            if (currentId == id) {
                return mid; // ID found, return the index
            } else if (currentId < id) {
                left = mid + 1; // Search in the right half
            } else {
                right = mid - 1; // Search in the left half
            }
        }

        return -1; // ID not found
    }

    

    // Get ID method
    private int getIdFromEntity(T entity) {
        try {
            // Assuming the ID method is named "getId" and returns an Integer
            Method method = entity.getClass().getMethod("getId");
            return (int) method.invoke(entity);
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Entity does not have a getId method", e);
        } catch (Exception e) {
            throw new RuntimeException("Error retrieving ID from entity", e);
        }
    }

    // Helper method to get the node at a specific index
    @Override
    public T getEntry(int index) {
         if (index < 0 || index >= numberOfEntries) {
        throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + numberOfEntries);
    }

    Node currentNode;

    // Optimize traversal: Start from head or tail depending on index
    if (index < numberOfEntries / 2) {
        currentNode = headNode;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.next;
        }
    } else {
        currentNode = tailNode;
        for (int i = numberOfEntries - 1; i > index; i--) {
            currentNode = currentNode.prev;
        }
    }

    return currentNode.data;
    }

    
    // Helper method to get the node at a specific index
    private Node getNode(int index) {
        if (index < 0 || index >= numberOfEntries) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + numberOfEntries);
        }
        Node current = headNode;
        for (int i = 0; i < index; i++) {
            current = current.next; // Traverse to the node at the specified index
        }
        return current;
    }
    
    
    @Override
    public int getNumberOfEntries() {
        return numberOfEntries;
    }

    // New method to count entries that match a specific value
    public int countEntries(T value) {
        int count = 0;
        Node current = headNode;
        while (current != null) {
            if (current.data.equals(value)) {
                count++;
            }
            current = current.next;
        }
        return count;
    }

    // New method to check if an element exists in the list
    public boolean contains(T value) {
        Node current = headNode;
        while (current != null) {
            if (current.data.equals(value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}