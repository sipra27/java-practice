package functional_interface;
@FunctionalInterface
public interface Function<T, R> {
	R apply(T m);
}
