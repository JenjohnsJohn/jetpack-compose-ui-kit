package dev.jen.sample69
import org.junit.Test
import org.junit.Assert.assertEquals
class SampleTest {
    @Test fun boundaries() {
        assertEquals(20,adjust(20,1))
        assertEquals(0,adjust(0,-1))
        assertEquals(9,adjust(10,-1))
    }
}
