package io.github.lyphmods.essentials.core.trash;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConfirmationTest {
	private final Confirmation<TestStack> confirmation = new Confirmation<>(TestStack.OPS);
	private final TestStack sword = TestStack.of("sword", 1);

	@Test
	void secondClickInTimeConfirms() {
		assertFalse(confirmation.confirm(sword, 0));
		assertTrue(confirmation.isArmed(sword, 1000));
		assertTrue(confirmation.confirm(sword, 1000));
		assertFalse(confirmation.isArmed(sword, 1000));
	}

	@Test
	void lateOrDifferentClickArmsAgain() {
		confirmation.confirm(sword, 0);
		assertFalse(confirmation.confirm(sword, Confirmation.DELAY_MILLIS + 1));
		assertFalse(confirmation.confirm(TestStack.of("bow", 1), Confirmation.DELAY_MILLIS + 2));
		assertTrue(confirmation.confirm(TestStack.of("bow", 1), Confirmation.DELAY_MILLIS + 3));
	}

	@Test
	void valuableRule() {
		assertTrue(Valuables.isValuable(true, false, 0, false));
		assertTrue(Valuables.isValuable(false, true, 0, false));
		assertTrue(Valuables.isValuable(false, false, 2, false));
		assertTrue(Valuables.isValuable(false, false, 0, true));
		assertFalse(Valuables.isValuable(false, false, 1, false));
	}
}
