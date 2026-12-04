

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import static org.junit.Assert.*;

import org.junit.Test;

public class GameControllerTest {
	
	private GameController gc;
	@Before
	public void setUp() throws Exception {
	gc = new GameController();
	}
	@After
	public void tearDown() throws Exception {
	gc = null;
	}
	@Test
	public void testGameController() {
		assertNotNull(gc.getSpaceCraft());
	}
	@Test
	public void testCheckGameResult() {
	gc.getSpaceCraft().setAltitude(10);
	assertEquals(0,gc.checkGameResult());
	}

}
