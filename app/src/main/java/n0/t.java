package n0;

public final class t implements l9.q {
    public final w p;

    public t(w owner) {
        this.p = owner;
    }

    @Override
    public Object l(Object first, Object second, Object third) {
        return Boolean.valueOf(w.s2(p, ((Integer) first).intValue(), ((Integer) second).intValue(), ((Boolean) third).booleanValue()));
    }
}
