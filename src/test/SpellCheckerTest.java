package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	// @Test
	// void test() {
	// 	fail("Not yet implemented");
	// }

	@Test
	void SpellCheckerWordCount() {
		// 1. Construct objects to be tested 
		SpellChecker checker = new SpellChecker();
		// 2. Call the method being testd 
		int words = checker.getNumberOfWords();

		// 3. Use assertions to verify results
		assertEquals(0, words);
	}

	@Test
	void SpellCheckerAddWordCount() {
		// 1. Construct objects to be tested 
		SpellChecker checker = new SpellChecker();
		int initialCount = checker.getNumberOfWords();
		// 2. Call the method being testd 
		checker.addWord("cat");
		int countAfter = checker.getNumberOfWords();
		int diff = initialCount - countAfter;

		// 3. Use assertions to verify results
		assertEquals(1, diff);
	}

	@Test
	void SpellCheckerDuplicateWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		int initialCount = checker.getNumberOfWords();

		checker.addWord("cat");
		int countAfter = checker.getNumberOfWords();
		int diff = initialCount - countAfter;

		assertEquals(0, diff);
	}

	
	@Test
	void SpellCheckerCorrectSpelling() {
		SpellChecker checker = new SpellChecker();
		String newWord="properly";
		boolean found=checker.correctSpelling(newWord);
		assertEquals(true, found);
	}

	@Test
	void SpellCheckerIncorrectSpelling() {
		SpellChecker checker = new SpellChecker();
		String newWord="properlydsm";
		boolean found=checker.correctSpelling(newWord);
		assertEquals(false, found);
	}

	@Test
	void SpellCheckerCaseIgnored() {
		SpellChecker checker = new SpellChecker();
		String newWord="ProPerLy";
		boolean found=checker.correctSpelling(newWord);
		assertEquals(true, found);
	}

	@Test
	void SpellCheckerWordRecommendation() {
		SpellChecker checker = new SpellChecker();
		String newWord="bamk";
		String closestWord=checker.closestWord(newWord);
		assertEquals("bank", closestWord);
	}

	@Test
	void SpellCheckerRecommendationAlreadyCorrect() {
		SpellChecker checker = new SpellChecker();
		// checker.addWord("properly");
		String newWord="bank";
		String closestWord=checker.closestWord(newWord);
		assertEquals("bank", closestWord);
	}

	
	@Test
	void SpellCheckerSpacesInWord() {
		SpellChecker checker = new SpellChecker();
		String newWord=" bank ";
		boolean found=checker.correctSpelling(newWord);
		assertEquals(true, found);
	}

	// checking that if it's is correct and in spell checker, its won't work 
	@Test
	void SpellCheckerWordNoApostrophe() {
		SpellChecker checker = new SpellChecker();
		String newWord="its";
		boolean found=checker.correctSpelling(newWord);
		assertEquals(false, found);
	}


}
