package io.github.lyphmods.essentials.core.trash;

/**
 * The "click again to destroy" step for valuable stacks: a first click arms it for one kind of
 * stack, a second click on the same stack within the delay confirms.
 *
 * @param <S> the stack type
 */
public final class Confirmation<S> {
	public static final long DELAY_MILLIS = 3000;

	private final StackOps<S> ops;
	private S armedFor;
	private long armedAt;

	public Confirmation(StackOps<S> ops) {
		this.ops = ops;
		this.armedFor = ops.empty();
	}

	/**
	 * Called on each click that would throw {@code held}.
	 *
	 * @return true if the click may throw now, false if it only armed the confirmation
	 */
	public boolean confirm(S held, long now) {
		if (isArmed(held, now)) {
			disarm();
			return true;
		}
		armedFor = held;
		armedAt = now;
		return false;
	}

	/** Whether a click on {@code held} now would confirm (the slot shows red). */
	public boolean isArmed(S held, long now) {
		return !ops.isEmpty(armedFor) && !ops.isEmpty(held) && ops.sameItem(armedFor, held)
				&& ops.count(armedFor) == ops.count(held) && now - armedAt <= DELAY_MILLIS;
	}

	public void disarm() {
		armedFor = ops.empty();
	}
}
