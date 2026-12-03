package edu.epcc.cosc2336.impl;

import java.util.ArrayList;
import java.util.NoSuchElementException;

import edu.epcc.cosc2336.ds.CallQueue;
import edu.epcc.cosc2336.model.Call;

/**
 * TODO (Part B3): implement a binary max-heap of Call.
 *
 * Priority rules (highest first):
 *   - higher severity wins;
 *   - equal severity: earlier arrival time wins.
 *   The arrival time is stored as "HH:MM:SS" — plain String compare works.
 *
 * Suggested fields:
 *   private final ArrayList<Call> heap = new ArrayList<>();
 *     (index 0 is the root)
 *
 * Suggested private helpers:
 *   int parent(int i)   { return (i - 1) / 2; }
 *   int left(int i)     { return 2 * i + 1; }
 *   int right(int i)    { return 2 * i + 2; }
 *   void siftUp(int i)
 *   void siftDown(int i)
 *   int compare(Call a, Call b)   // returns positive if 'a' has higher priority
 *
 * Testing hints (Part C1):
 *   - pop() on an empty queue should throw (document which exception).
 *   - Equal-severity calls must come out in arrival order.
 *   - Push 10,000 random calls; pop them all; the sequence must be
 *     non-increasing in priority.
 */
public class CallQueueImpl implements CallQueue {
    private final ArrayList<Call> heap = new ArrayList<>();
    private int parent(int i) {
            return (i - 1) / 2;
        }

        private int left(int i) {
            return 2 * i + 1;
        }

        private int right(int i) {
            return 2 * i + 2;
        }

        private void swap(int i, int j) {
            Call temp = heap.get(i);
            heap.set(i, heap.get(j));
            heap.set(j, temp);
        }

        private int compare(Call a, Call b) {
            int severity = Integer.compare(a.getSeverity(), b.getSeverity());

            if (severity != 0) {
                return severity;
            }

            return b.getArrivalTime().compareTo(a.getArrivalTime());
        }

        private void siftUp(int i) {
            while (i > 0) {
                int p = parent(i);

                if (compare(heap.get(i), heap.get(p)) <= 0) {
                    break;
                }

                swap(i, p);
                i = p;
            }
        }

        private void siftDown(int i) {
            while (true) {
                int l = left(i);
                int r = right(i);
                int largest = i;

                if (l < heap.size() &&
                    compare(heap.get(l), heap.get(largest)) > 0) {
                    largest = l;
                }

                if (r < heap.size() &&
                    compare(heap.get(r), heap.get(largest)) > 0) {
                    largest = r;
                }

                if (largest == i) {
                    break;
                }

                swap(i, largest);
                i = largest;
            }
        }

        @Override
        public void push(Call call) {
            heap.add(call);
            siftUp(heap.size() - 1);
        }
        
        @Override
        public Call pop() {
            if (empty()) {
                throw new NoSuchElementException("Queue is empty");
            }

            Call highest = heap.get(0);
            Call last = heap.remove(heap.size() - 1);

            if (!empty()) {
                heap.set(0, last);
                siftDown(0);
            }

            return highest;
        }

        @Override
        public Call peek() {
            if (empty()) {
                throw new NoSuchElementException("Queue is empty");
            }

                return heap.get(0);
        }


        @Override
        public int size() {
            return heap.size();
        }

        @Override
        public boolean empty() {
            return heap.isEmpty();
        }
    }
