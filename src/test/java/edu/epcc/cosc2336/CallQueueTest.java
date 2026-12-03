package edu.epcc.cosc2336;

import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import edu.epcc.cosc2336.impl.CallQueueImpl;
import edu.epcc.cosc2336.model.Call;


class CallQueueTest {

    @Test
    void testSeverityOrder() {
        CallQueueImpl queue = new CallQueueImpl();

        queue.push(new Call("C1", "08:00:00", 2, 1));
        queue.push(new Call("C2", "08:05:00", 5, 2));
        queue.push(new Call("C3", "08:10:00", 3, 3));

        assertEquals("C2", queue.pop().getId());
        assertEquals("C3", queue.pop().getId());
        assertEquals("C1", queue.pop().getId());
    }

    @Test
    void testArrivalTimeTie() {
        CallQueueImpl queue = new CallQueueImpl();

        queue.push(new Call("C1", "09:00:00", 5, 1));
        queue.push(new Call("C2", "08:00:00", 5, 2));

        assertEquals("C2", queue.pop().getId());
        assertEquals("C1", queue.pop().getId());
    }

    @Test
    void testEmptyQueue() {
        CallQueueImpl queue = new CallQueueImpl();

        assertTrue(queue.empty());
        assertThrows(NoSuchElementException.class,
                () -> queue.pop());
    }

    @Test
    void testPeek() {
        CallQueueImpl queue = new CallQueueImpl();

        queue.push(new Call("C1", "08:00:00", 5, 1));

        assertEquals("C1", queue.peek().getId());
        assertEquals(1, queue.size());
    }

    @Test
    void testSize() {
        CallQueueImpl queue = new CallQueueImpl();

        assertEquals(0, queue.size());

        queue.push(new Call("C1", "08:00:00", 3, 1));
        queue.push(new Call("C2", "08:05:00", 4, 2));

        assertEquals(2, queue.size());

        queue.pop();

        assertEquals(1, queue.size());

        queue.pop();

        assertTrue(queue.empty());
    }
}
