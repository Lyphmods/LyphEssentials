package io.github.lyphmods.essentials.core.trash;

/**
 * One player's trash can (docs/SPEC.md §2): holds the last thrown stack so it can be taken back
 * until the can is {@linkplain #clear() cleared}. Throwing replaces the content, except when the
 * same item is thrown again and still fits, which adds to it.
 *
 * <p>Plain Java and reusable: it knows nothing about screens or the network, only about the stack
 * held by the mouse. Every method takes what the player holds and returns what they hold after.
 *
 * @param <S> the stack type
 */
public final class TrashCan<S> {
	private final StackOps<S> ops;
	private S content;

	public TrashCan(StackOps<S> ops) {
		this.ops = ops;
		this.content = ops.empty();
	}

	/** What would be taken back right now (empty if nothing). */
	public S content() {
		return content;
	}

	/**
	 * Throws the held stack, or one item of it.
	 *
	 * @param held what the mouse holds
	 * @param one  throw a single item instead of the whole stack
	 * @return what the mouse holds afterwards
	 */
	public S throwAway(S held, boolean one) {
		if (ops.isEmpty(held)) {
			return held;
		}
		int amount = one ? 1 : ops.count(held);
		boolean merge = !ops.isEmpty(content) && ops.sameItem(content, held)
				&& ops.count(content) + amount <= ops.maxCount(content);
		content = ops.withCount(held, merge ? ops.count(content) + amount : amount);
		return ops.withCount(held, ops.count(held) - amount);
	}

	/**
	 * Takes the content back into the hand: all of it into an empty hand, or as much as fits onto
	 * an identical held stack. A different held stack takes nothing back.
	 *
	 * @return what the mouse holds afterwards
	 */
	public S takeBack(S held) {
		if (ops.isEmpty(content)) {
			return held;
		}
		if (ops.isEmpty(held)) {
			S taken = content;
			content = ops.empty();
			return taken;
		}
		if (!ops.sameItem(held, content)) {
			return held;
		}
		int moved = Math.min(ops.count(content), ops.maxCount(held) - ops.count(held));
		content = ops.withCount(content, ops.count(content) - moved);
		return ops.withCount(held, ops.count(held) + moved);
	}

	/** Destroys the content for good. */
	public void clear() {
		content = ops.empty();
	}
}
