package HigherOrderFunction;

@FunctionalInterface
public interface Predicate<T> {

	public boolean test(T a);
}
