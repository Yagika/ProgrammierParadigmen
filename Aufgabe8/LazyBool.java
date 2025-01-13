import java.util.function.Supplier;

@FunctionalInterface
interface LazyBool extends Supplier<Bool> {
    static final LazyBool TRUE = () -> True.VALUE;
    static final LazyBool FALSE = () -> False.VALUE;

    default <T> Supplier<T> ifThenElse(Supplier<T> t, Supplier<T> f) {
        return () -> get().ifThenElse(t, f).get();
    }

    default LazyBool negate() {
        return () -> get().ifThenElse(False.VALUE, True.VALUE);
    }

    default LazyBool and(LazyBool b) {
        return () -> get().ifThenElse(b, FALSE).get();
    }

    default LazyBool or(LazyBool b) {
        return () -> get().ifThenElse(TRUE, b).get();
    }
}