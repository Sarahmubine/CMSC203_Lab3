package Lab3;

import static org.junit.Assert.*;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class GradeBookTester {

private GradeBook gb1;

@Before
public void setUp() throws Exception {
gb1 = new GradeBook(5);
gb1.addScore(90);
gb1.addScore(80);
gb1.addScore(70);
}

@After
public void tearDown() throws Exception {
gb1 = null;
}

@Test
public void testAddScore() {
assertTrue(gb1.addScore(85));
assertEquals(4, gb1.getScoreSize());
}

@Test
public void testSum() {
assertEquals(240.0, gb1.sum(), 0.001);
}

@Test
public void testMinimum() {
assertEquals(70.0, gb1.minimum(), 0.001);
}

@Test
public void testFinalScore() {
assertEquals(170.0, gb1.finalScore(), 0.001);
}
}