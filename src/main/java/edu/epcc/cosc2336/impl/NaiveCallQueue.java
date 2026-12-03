package edu.epcc.cosc2336.impl;

import java.util.ArrayList;

import edu.epcc.cosc2336.model.Call;

public class NaiveCallQueue {

    private final ArrayList<Call> calls = new ArrayList<>();

    public void push(Call call) {
        calls.add(call);
    }

    public Call pop() {
        int best = 0;

        for (int i = 1; i < calls.size(); i++) {
            Call a = calls.get(i);
            Call b = calls.get(best);

            if (a.getSeverity() > b.getSeverity() ||
                (a.getSeverity() == b.getSeverity() &&
                 a.getArrivalTime().compareTo(b.getArrivalTime()) < 0)) {
                best = i;
            }
        }

        return calls.remove(best);
    }

    public boolean empty() {
        return calls.isEmpty();
    }
}
