package simplelist;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class SimpleListTest {
    private SimpleList<Integer> testList;

    @BeforeEach
    public void init() {
        testList = new SimpleList<Integer>();
    }

}
