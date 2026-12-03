package edu.epcc.cosc2336;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

import edu.epcc.cosc2336.impl.UnitTableImpl;
import edu.epcc.cosc2336.model.Unit;
import edu.epcc.cosc2336.model.UnitStatus;

class UnitTableTest {

    @Test
    void testInsertAndFind() {
        UnitTableImpl table = new UnitTableImpl();
        Unit unit = new Unit("U1", "AMB",
                UnitStatus.AVAILABLE, 1);

        table.insert("U1", unit);

        assertEquals(unit, table.find("U1"));
        assertNull(table.find("U2"));
    }

    @Test
    void testUpdateStatus() {
        UnitTableImpl table = new UnitTableImpl();

        table.insert("U1", new Unit("U1", "AMB",
                UnitStatus.AVAILABLE, 1));

        table.updateStatus("U1", UnitStatus.EN_ROUTE);

        assertEquals(UnitStatus.EN_ROUTE,
                table.find("U1").getStatus());
    }

    @Test
    void testRemove() {
        UnitTableImpl table = new UnitTableImpl();

        table.insert("U1", new Unit("U1", "AMB",
                UnitStatus.AVAILABLE, 1));

        table.remove("U1");

        assertNull(table.find("U1"));
    }

    @Test
    void testCollision() {
        UnitTableImpl table = new UnitTableImpl();

        Unit a = new Unit("Aa", "AMB",
                UnitStatus.AVAILABLE, 1);
        Unit b = new Unit("BB", "FIRE",
                UnitStatus.AVAILABLE, 2);

        table.insert("Aa", a);
        table.insert("BB", b);

        assertEquals(a, table.find("Aa"));
        assertEquals(b, table.find("BB"));
    }

    @Test
    void testResize() {
        UnitTableImpl table = new UnitTableImpl();

        for (int i = 0; i < 13; i++) {
            String id = "U" + i;

            table.insert(id, new Unit(id, "AMB",
                    UnitStatus.AVAILABLE, i));
        }

        assertEquals(13.0 / 32, table.loadFactor(), 0.0001);

        for (int i = 0; i < 13; i++) {
            assertNotNull(table.find("U" + i));
        }
    }
}