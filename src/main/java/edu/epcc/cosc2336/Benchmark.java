package edu.epcc.cosc2336;

import java.util.Arrays;
import java.util.SplittableRandom;

import edu.epcc.cosc2336.impl.CallQueueImpl;
import edu.epcc.cosc2336.impl.NaiveCallQueue;
import edu.epcc.cosc2336.model.Call;

public class Benchmark {

    private static Call[] generateCalls(int n) {
        SplittableRandom random = new SplittableRandom(42);
        Call[] calls = new Call[n];

        for (int i = 0; i < n; i++) {
            calls[i] = new Call(
                "C-" + i,
                "09:00:00",
                random.nextInt(5) + 1,
                1
            );
        }

        return calls;
    }

    private static long timeHeap(Call[] calls) {
        CallQueueImpl queue = new CallQueueImpl();

        long start = System.nanoTime();

        for (Call call : calls) {
            queue.push(call);
        }

        while (!queue.empty()) {
            queue.pop();
        }

        return System.nanoTime() - start;
    }

    private static long timeNaive(Call[] calls) {
        NaiveCallQueue queue = new NaiveCallQueue();

        long start = System.nanoTime();

        for (Call call : calls) {
            queue.push(call);
        }

        while (!queue.empty()) {
            queue.pop();
        }

        return System.nanoTime() - start;
    }

    public static void main(String[] args) {

        int[] sizes = {1000, 10000, 100000};

        // Warm-up runs
        Call[] warmup = generateCalls(1000);

        for (int i = 0; i < 5; i++) {
            timeHeap(warmup);
            timeNaive(warmup);
        }

        System.out.println("Size,Heap_ms,Naive_ms");

        for (int n : sizes) {
            Call[] calls = generateCalls(n);

            long[] heapTimes = new long[5];
            long[] naiveTimes = new long[5];

            for (int i = 0; i < 5; i++) {
                heapTimes[i] = timeHeap(calls);
                naiveTimes[i] = timeNaive(calls);
            }

            Arrays.sort(heapTimes);
            Arrays.sort(naiveTimes);

            System.out.printf(
                "%d,%.4f,%.4f%n",
                n,
                heapTimes[2] / 1000000.0,
                naiveTimes[2] / 1000000.0
            );
        }
    }
}