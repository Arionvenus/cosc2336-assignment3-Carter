package edu.epcc.cosc2336.impl;

import java.util.ArrayList;

import edu.epcc.cosc2336.ds.UnitTable;
import edu.epcc.cosc2336.model.Unit;
import edu.epcc.cosc2336.model.UnitStatus;

/**
 * TODO (Part B3): implement a hash table from scratch.
 *
 * Requirements:
 *   - Key is the unit ID (String).
 *   - Average O(1) insert, find, update, remove.
 *   - Document (right here in this comment) the hash function you chose
 *     and the collision strategy. Separate chaining with a linked list of
 *     entries is a reasonable choice.
 *   - Resize when loadFactor() exceeds 0.75 (typically: double the bucket
 *     count, rehash every entry).
 *   - all() iterates every currently-stored Unit (order does not matter).
 *
 * Suggested fields:
 *   private Entry[] buckets;   // Entry = { String key, Unit value, Entry next }
 *   private int size;          // number of live entries
 *
 * Testing hints (Part C1):
 *   - find() on a missing ID must return null (not throw).
 *   - update-then-find must reflect the new status.
 *   - After enough inserts to trigger a resize, all previous keys must
 *     still be findable and loadFactor() must drop back below 0.75.
 *   - You can force collisions by inserting keys you know hash to the same
 *     bucket, then verify all of them are retrievable.
 */
public class UnitTableImpl implements UnitTable {

    private int capacity = 16;
    private int size = 0;

    private ArrayList<ArrayList<Unit>> buckets = new ArrayList<>();

    public UnitTableImpl() {
        for (int i = 0; i < capacity; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    private int hash(String id) {
        return Math.floorMod(id.hashCode(), capacity);
    }

    private void resize() {
        ArrayList<ArrayList<Unit>> oldBuckets = buckets;

        capacity *= 2;
        buckets = new ArrayList<>();

        for (int i = 0; i < capacity; i++) {
            buckets.add(new ArrayList<>());
        }

        for (ArrayList<Unit> bucket : oldBuckets) {
            for (Unit unit : bucket) {
                int index = hash(unit.getId());
                buckets.get(index).add(unit);
            }
        }
    }

    @Override
    public void insert(String id, Unit unit) {
        int index = hash(id);
        ArrayList<Unit> bucket = buckets.get(index);

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getId().equals(id)) {
                bucket.set(i, unit);
                return;
            }
        }

        bucket.add(unit);
        size++;

        if (loadFactor() > 0.75) {
            resize();
        }
    }

    @Override
    public Unit find(String id) {
        int index = hash(id);

        for (Unit unit : buckets.get(index)) {
            if (unit.getId().equals(id)) {
                return unit;
            }
        }

        return null;
    }

    @Override
    public void updateStatus(String id, UnitStatus status) {
        Unit unit = find(id);

        if (unit != null) {
            unit.setStatus(status);
        }
    }

    @Override
    public void remove(String id) {
        ArrayList<Unit> bucket = buckets.get(hash(id));

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getId().equals(id)) {
                bucket.remove(i);
                size--;
                return;
            }
        }
    }

    @Override
    public double loadFactor() {
        return (double) size / capacity;
    }

    @Override
    public Iterable<Unit> all() {
        ArrayList<Unit> units = new ArrayList<>();

        for (ArrayList<Unit> bucket : buckets) {
            units.addAll(bucket);
        }

        return units;
    }
}
