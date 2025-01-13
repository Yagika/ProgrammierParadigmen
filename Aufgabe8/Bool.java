interface Bool {
    <A> A ifThenElse(A t, A f);
    default Bool negate() { return ifThenElse(False.VALUE, True.VALUE); }
    default Bool and(Bool b) { return ifThenElse(b, False.VALUE); }
    default Bool or(Bool b) { return ifThenElse(True.VALUE, b); }
}