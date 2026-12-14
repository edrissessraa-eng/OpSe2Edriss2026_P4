package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FahrradTest {

	@Test
	void test() {
		Fahrrad fahrrad=new Fahrrad("Giant Revolt", "678", "Gravelbike", 'H', new String[] {"X","XL"});
		assertTrue(()->fahrrad.getName().equals("Giant Revolt"));
	}
	@Test
	void testExc() {
		Throwable exc= assertThrows(IllegalArgumentException.class, ()->{
			new Fahrrad("Giant Revolt", "678", "Gravelbike", 'H', null);
		});
	}

}
/* Testfall: Giant Revolt, 678, Gravelbike, Herren ,X,XL*/
