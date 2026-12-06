package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DishStackTest {

    @Test void newStackIsEmpty() {
        DishStack stack = new DishStack(3);
        assertEquals(0, stack.size());
        assertTrue(stack.isEmpty());
        assertFalse(stack.isFull());
    }

    @Test void pushIncreasesSize() {
        DishStack stack = new DishStack(3);
        stack.push(new Dish("Plate"));
        assertEquals(1, stack.size());
        stack.push(new Dish("Bowl"));
        assertEquals(2, stack.size());
    }

    @Test void popReturnsDishesInLifoOrder() {
        DishStack stack = new DishStack(3);
        Dish plate = new Dish("Plate");
        Dish bowl = new Dish("Bowl");
        Dish saucer = new Dish("Saucer");
        stack.push(plate);
        stack.push(bowl);
        stack.push(saucer);

        assertSame(saucer, stack.pop());
        assertSame(bowl, stack.pop());
        assertSame(plate, stack.pop());
        assertEquals(0, stack.size());
    }

    @Test void peekReturnsTopWithoutRemoving() {
        DishStack stack = new DishStack(3);
        Dish plate = new Dish("Plate");
        Dish bowl = new Dish("Bowl");
        stack.push(plate);
        stack.push(bowl);

        assertSame(bowl, stack.peek());
        assertSame(bowl, stack.peek());
        assertEquals(2, stack.size());
    }

    @Test void pushOntoFullStackLeavesItUnchanged() {
        DishStack stack = new DishStack(2);
        Dish plate = new Dish("Plate");
        Dish bowl = new Dish("Bowl");
        stack.push(plate);
        stack.push(bowl);
        assertTrue(stack.isFull());

        stack.push(new Dish("Mug"));

        assertEquals(2, stack.size());
        assertSame(bowl, stack.peek());
        assertSame(bowl, stack.pop());
        assertSame(plate, stack.pop());
    }

    @Test void popOnEmptyStackReturnsNull() {
        DishStack stack = new DishStack(2);
        assertNull(stack.pop());
        assertEquals(0, stack.size());
    }

    @Test void peekOnEmptyStackReturnsNull() {
        DishStack stack = new DishStack(2);
        assertNull(stack.peek());
        assertEquals(0, stack.size());
    }

    @Test void canPushAgainAfterPopFromFullStack() {
        DishStack stack = new DishStack(2);
        stack.push(new Dish("Plate"));
        stack.push(new Dish("Bowl"));
        stack.pop();

        Dish mug = new Dish("Mug");
        stack.push(mug);

        assertEquals(2, stack.size());
        assertSame(mug, stack.peek());
    }

    @Test void clearEmptiesTheStack() {
        DishStack stack = new DishStack(3);
        stack.push(new Dish("Plate"));
        stack.push(new Dish("Bowl"));

        stack.clear();

        assertEquals(0, stack.size());
        assertTrue(stack.isEmpty());
        assertNull(stack.peek());
        assertNull(stack.pop());
    }

    @Test void stackIsUsableAfterClear() {
        DishStack stack = new DishStack(2);
        stack.push(new Dish("Plate"));
        stack.push(new Dish("Bowl"));
        stack.clear();

        Dish mug = new Dish("Mug");
        stack.push(mug);

        assertEquals(1, stack.size());
        assertSame(mug, stack.peek());
    }
}