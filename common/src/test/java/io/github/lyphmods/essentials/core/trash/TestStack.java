package io.github.lyphmods.essentials.core.trash;

/** A stack for tests: an item name, a count and a stack limit. */
record TestStack(String item, int count, int max) {
	static final TestStack EMPTY = new TestStack("", 0, 64);

	static TestStack of(String item, int count) {
		return new TestStack(item, count, 64);
	}

	static final StackOps<TestStack> OPS = new StackOps<>() {
		@Override
		public TestStack empty() {
			return EMPTY;
		}

		@Override
		public boolean isEmpty(TestStack stack) {
			return stack.count() <= 0;
		}

		@Override
		public int count(TestStack stack) {
			return stack.count();
		}

		@Override
		public int maxCount(TestStack stack) {
			return stack.max();
		}

		@Override
		public boolean sameItem(TestStack a, TestStack b) {
			return a.item().equals(b.item());
		}

		@Override
		public TestStack withCount(TestStack stack, int count) {
			return count <= 0 ? EMPTY : new TestStack(stack.item(), count, stack.max());
		}
	};
}
