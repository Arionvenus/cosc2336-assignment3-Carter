package edu.epcc.cosc2336;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import edu.epcc.cosc2336.impl.RoadNetworkImpl;
import edu.epcc.cosc2336.model.Route;

class RoadNetworkTest {

    @Test
    void testShortestPath() {
        RoadNetworkImpl roads = new RoadNetworkImpl();

        roads.addRoad(1, 2, 4, false);
        roads.addRoad(1, 3, 2, false);
        roads.addRoad(3, 4, 3, false);
        roads.addRoad(2, 4, 7, false);
        roads.addRoad(4, 5, 2, false);
        roads.addRoad(5, 6, 1, false);
        roads.addRoad(1, 6, 20, false);

        Route route = roads.shortestPath(1, 6);

        assertTrue(route.isReachable());
        assertEquals(List.of(1, 3, 4, 5, 6),
                     route.getPath());
        assertEquals(8.0, route.getTotalMinutes(), 0.001);
    }

    @Test
    void testOneWayRoad() {
        RoadNetworkImpl roads = new RoadNetworkImpl();

        roads.addRoad(1, 2, 5, true);

        assertTrue(roads.shortestPath(1, 2).isReachable());
        assertFalse(roads.shortestPath(2, 1).isReachable());
    }

    @Test
    void testTwoWayRoad() {
        RoadNetworkImpl roads = new RoadNetworkImpl();

        roads.addRoad(1, 2, 5, false);

        assertTrue(roads.shortestPath(1, 2).isReachable());
        assertTrue(roads.shortestPath(2, 1).isReachable());
    }

    @Test
    void testUnreachableDestination() {
        RoadNetworkImpl roads = new RoadNetworkImpl();

        roads.addRoad(1, 2, 5, false);
        roads.addRoad(3, 4, 2, false);

        Route route = roads.shortestPath(1, 4);

        assertFalse(route.isReachable());
        assertTrue(route.getPath().isEmpty());
        assertEquals(Double.POSITIVE_INFINITY,
                     route.getTotalMinutes());
    }

    @Test
    void testSameLocation() {
        RoadNetworkImpl roads = new RoadNetworkImpl();

        roads.addRoad(1, 2, 5, false);

        Route route = roads.shortestPath(1, 1);

        assertTrue(route.isReachable());
        assertEquals(List.of(1), route.getPath());
        assertEquals(0.0, route.getTotalMinutes(), 0.001);
    }
}