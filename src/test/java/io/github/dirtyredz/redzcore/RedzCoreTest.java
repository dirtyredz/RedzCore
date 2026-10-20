package io.github.dirtyredz.redzcore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RedzCoreTest {
    @Test
    void modIdIsStable() {
        assertEquals("redzcore", RedzCore.MOD_ID);
    }
}
