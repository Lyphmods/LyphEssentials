package io.github.lyphmods.essentials.core.trash;

/**
 * What {@link TrashCan} needs to know about a stack of items, so it stays plain Java: Minecraft's
 * ItemStack in the game, a small record in the tests. Stacks are treated as values: operations
 * return new stacks and never change their arguments.
 *
 * @param <S> the stack type
 */
public interface StackOps<S> {
	S empty();

	boolean isEmpty(S stack);

	int count(S stack);

	/** How many items of this kind fit in one stack. */
	int maxCount(S stack);

	/** Whether two stacks hold the same item with the same data, so they can be merged. */
	boolean sameItem(S a, S b);

	/** A copy of {@code stack} with {@code count} items (0 gives the empty stack). */
	S withCount(S stack, int count);
}
