package edu.epcc.cosc2336;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import org.junit.jupiter.api.Test;

class DispatchTest {

    @Test
    void testDispatch() {
        assertDoesNotThrow(() ->
            Dispatch.main(new String[]{
                "data/roads.csv",
                "data/units.csv",
                "data/calls.csv"
            })
        );
    }
}