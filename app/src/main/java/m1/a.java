package m1;

/* R973 recovery of the DEX Runnable wrapper captured by m1/b. */
public final class a implements Runnable {
    public final b p;

    public a(b owner) {
        this.p = owner;
    }

    @Override
    public final void run() {
        b.a(this.p);
    }
}
