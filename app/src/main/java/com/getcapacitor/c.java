package com.getcapacitor;

public final class c implements Runnable {
    public final h p;
    public final x0 q;
    public final String r;
    public final v0 s;

    public c(h p, x0 q, String r, v0 s) {
        this.p = p;
        this.q = q;
        this.r = r;
        this.s = s;
    }

    @Override
    public void run() {
        h.a(p, q, r, s);
    }
}
