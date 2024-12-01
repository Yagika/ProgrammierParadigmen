import TestFiles.AdminSetTest;
import TestFiles.ApSetTest;
import TestFiles.CounterAndRCounterTest;
import main.*;

import java.util.Iterator;

public class Test {
    public static void main(String[] args) {
        CounterAndRCounterTest.runTests();
        AdminSetTest.runTests();
        ApSetTest.runTests();
    }
}
