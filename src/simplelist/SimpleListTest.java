package simplelist;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleListTest {
    private static final double DELTA = 0.00000001;

    private SimpleList<Integer> testList;

    @BeforeEach
    public void init() {
        testList = new SimpleList<Integer>();
    }

    @Test
    public void givenTestList_whenNothingChanged_thenListSize0() {
        assertEquals(0, testList.size());
    }

    @Test
    public void givenTestList_whenAppendNewNumber_thenListSize1() {
        testList.append(1);
        assertEquals(1, testList.size());
    }

    @Test
    public void givenTestList_whenAppendNumber_thenGetNumber() {
        testList.append(42);
        assertEquals(42, testList.get(0));
    }

    @Test
    public void givenTestList_whenChangePositionAt2UsingSet_thenGetPosition2() {
        testList.append(4);
        testList.append(8);
        testList.append(14);
        testList.append(16);
        testList.set(2, 15);
        assertEquals(15, testList.get(2));
    }

    @Test
    public void givenTestList_whenSetPositionAt0_thenThrowsException() {

        assertThrows(IndexOutOfBoundsException.class, () -> {
            testList.set(0, 10);
        });
    }

    @Test
    public void givenTestList_whenLoopAppends0To49_thenListSize50AndPosition25Is25() {
        for (int i = 0; i <= 49; i++) {
            testList.append(i);
        }

        assertEquals(50, testList.size());
        assertEquals(25, testList.get(25));
    }

    @Test
    public void givenNothing_whenCreateDoubleListAppendDouble_thenGetDouble() {
        SimpleList<Double> doubleList = new SimpleList<Double>();
        doubleList.append(2.5);

        assertEquals(2.5, doubleList.get(0), DELTA);
    }

}
