package com.getcapacitor;

public final class d implements Runnable {
    public final h p;
    public final String q;
    public final android.webkit.ValueCallback r;

    public d(h p, String q, android.webkit.ValueCallback r) {
        this.p = p;
        this.q = q;
        this.r = r;
    }

    @Override
    public void run() {
        h.c(p, q, r);
    }
}
