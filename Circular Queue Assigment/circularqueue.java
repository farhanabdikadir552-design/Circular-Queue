
package ch4;

import java.util.Scanner;

class CircularQueue {

    int[] queue;
    int front = 0;
    int rear = -1;
    int size = 0;
    int capacity;
    // Constructor
    CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
    }
    // Check Empty
    boolean isEmpty() {
        return size == 0;
    }
    // Check Full
    boolean isFull() {
        return size == capacity;
    }
    // Check Duplicate
    boolean isDuplicate(int value) {
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity;
            if (queue[index] == value) {
                return true;
            }
        }
        return false;
    }
    // Enqueue
    void enqueue(int value) {

        if (isFull()) {
            System.out.println("Queue is full");
        }

        else if (isDuplicate(value)) {
            System.out.println("Duplicate value not allowed");
        }
        else {
            rear = (rear + 1) % capacity;
            queue[rear] = value;
            size++;
            return;
        }
    }
    // Dequeue
    void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        }
        else {
            int removed = queue[front];
            front = (front + 1) % capacity;
            size--;
            if (size == 0) {
                front = 0;
                rear = -1;
            }
            System.out.println("Removed: " + removed);
        }
    }
    // Display
    void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        }
        else {
            System.out.print("Queue: ");
            for (int i = 0; i < size; i++) {
                int index = (front + i) % capacity;
                System.out.print(queue[index] + " ");
            }
            System.out.println();
        }
    }
    //  Search
    void search(int value) {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        }
        else if (isDuplicate(value)) {
            System.out.println("value found");
        }
        else {
            System.out.println("value not found");
        }
    }
    // Main Method
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter queue capacity: ");
        int capacity = input.nextInt();
        while (capacity <= 0) {
            System.out.print("Enter positive capacity: ");
            capacity = input.nextInt();
        }
        CircularQueue cq = new CircularQueue(capacity);
        int choice = 0;
        while (choice != 5) {
            System.out.println(" CIRCULAR QUEUE ");
            System.out.println("1 Enqueue");
            System.out.println("2 Dequeue");
            System.out.println("3 Display");
            System.out.println("4 Search");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            if (choice == 1) {
                System.out.print("Enter value : ");
                int value = input.nextInt();
                cq.enqueue(value);
            }
            else if (choice == 2) {
                cq.dequeue();
            }
            else if (choice == 3) {
                cq.display();
            }
            else if (choice == 4) {
                System.out.print("Enter value to search: ");
                int value = input.nextInt();
                cq.search(value);
            }
            else {
                System.out.println("Invalid choice2");
            }
        }
    }
}
