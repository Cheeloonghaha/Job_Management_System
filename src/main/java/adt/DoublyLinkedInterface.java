/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

/**
 *
 * @author joelf
 */
public interface DoublyLinkedInterface<T> {
    public boolean add(T newEntry);
    public boolean update(T updatedObject);
    public boolean remove(Integer id);
    public boolean isEmpty();
    public void sort();
    public String displayAll();
    public int binarySearch(Integer id);
    public T getEntry(int index);
    public int getNumberOfEntries();
    
    // New method to check if an element exists in the list
    public boolean contains(T value);
    
    // Optional but useful additions
    //void clear();
    //boolean contains(T entry);
    //int indexOf(T entry);
    //boolean insertAt(int index, T newEntry);
    //T removeAt(int index);
}
