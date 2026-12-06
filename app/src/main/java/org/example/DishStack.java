package org.example;

public class DishStack {
    private Dish[] dishes;
    private int count;

    public DishStack(int maxSize) {
        dishes = new Dish[maxSize];
        count = 0;
    }

    public void push(Dish dish) {
        if (isFull()) {
            System.out.println("The stack is full! Could not add: " + dish.description);
            return;
        }
        dishes[count] = dish;
        count++;
    }

    public Dish pop() {
        if (isEmpty()) {
            System.out.println("The stack is empty! Nothing to pop.");
            return null;
        }
        count--;
        Dish top = dishes[count];
        dishes[count] = null;
        return top;
    }

    public Dish peek() {
        if (isEmpty()) {
            System.out.println("The stack is empty! Nothing to peek at.");
            return null;
        }
        return dishes[count - 1];
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == dishes.length;
    }

    public void clear() {
        for (int i = 0; i < count; i++) {
            dishes[i] = null;
        }
        count = 0;
    }
}