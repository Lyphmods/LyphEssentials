package io.github.lyphmods.essentials.core.trash;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TrashCanTest {
	private final TrashCan<TestStack> can = new TrashCan<>(TestStack.OPS);

	@Test
	void throwingTheWholeStackEmptiesTheHand() {
		assertEquals(TestStack.EMPTY, can.throwAway(TestStack.of("dirt", 32), false));
		assertEquals(TestStack.of("dirt", 32), can.content());
	}

	@Test
	void throwingOneKeepsTheRestAndSameItemAddsUp() {
		TestStack held = can.throwAway(TestStack.of("dirt", 3), true);
		held = can.throwAway(held, true);
		assertEquals(TestStack.of("dirt", 1), held);
		assertEquals(TestStack.of("dirt", 2), can.content());
	}

	@Test
	void differentItemReplacesTheContent() {
		can.throwAway(TestStack.of("dirt", 5), false);
		can.throwAway(TestStack.of("stone", 1), false);
		assertEquals(TestStack.of("stone", 1), can.content());
	}

	@Test
	void sameItemThatDoesNotFitReplaces() {
		can.throwAway(TestStack.of("dirt", 60), false);
		can.throwAway(TestStack.of("dirt", 10), false);
		assertEquals(TestStack.of("dirt", 10), can.content());
	}

	@Test
	void takeBackIntoAnEmptyHandTakesEverything() {
		can.throwAway(TestStack.of("dirt", 7), false);
		assertEquals(TestStack.of("dirt", 7), can.takeBack(TestStack.EMPTY));
		assertEquals(TestStack.EMPTY, can.content());
	}

	@Test
	void takeBackOntoTheSameItemTakesWhatFits() {
		can.throwAway(TestStack.of("dirt", 10), false);
		assertEquals(TestStack.of("dirt", 64), can.takeBack(TestStack.of("dirt", 60)));
		assertEquals(TestStack.of("dirt", 6), can.content());
	}

	@Test
	void takeBackWithAnotherItemInHandDoesNothing() {
		can.throwAway(TestStack.of("dirt", 10), false);
		assertEquals(TestStack.of("stone", 1), can.takeBack(TestStack.of("stone", 1)));
		assertEquals(TestStack.of("dirt", 10), can.content());
	}

	@Test
	void emptyHandThrowsNothingAndClearDestroys() {
		assertEquals(TestStack.EMPTY, can.throwAway(TestStack.EMPTY, false));
		can.throwAway(TestStack.of("dirt", 1), false);
		can.clear();
		assertEquals(TestStack.EMPTY, can.content());
		assertEquals(TestStack.EMPTY, can.takeBack(TestStack.EMPTY));
	}
}
