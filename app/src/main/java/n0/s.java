package n0;

public final class s implements l9.l {
    public final w p;
    public final q2.b0 q;

    public s(w owner, q2.b0 state) {
        this.p = owner;
        this.q = state;
    }

    @Override
    public Object m(Object value) {
        return Boolean.valueOf(w.n2(p, q, (t2.e) value));
    }
}
