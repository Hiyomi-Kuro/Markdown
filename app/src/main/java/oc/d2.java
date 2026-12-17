package oc;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d2 extends c9.a implements q1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d2 f14960q = new d2();

    private d2() {
        super(q1.f15017k);
    }

    @Override // oc.q1
    public y0 V(l9.l lVar) {
        return e2.f14973p;
    }

    @Override // oc.q1
    public Object X(c9.e eVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // oc.q1
    public boolean b() {
        return true;
    }

    @Override // oc.q1
    public void d(CancellationException cancellationException) {
    }

    /*
     * The production DEX class has no implementations for these two q1 methods,
     * so an interface dispatch reaches AbstractMethodError. Keep that observable
     * behavior explicit in Java, where javac otherwise rejects this concrete class.
     */
    @Override
    public boolean f() {
        throw new AbstractMethodError();
    }

    @Override
    public kc.h q() {
        throw new AbstractMethodError();
    }

    @Override // oc.q1
    public q1 getParent() {
        return null;
    }

    @Override // oc.q1
    public y0 r(boolean z10, boolean z11, l9.l lVar) {
        return e2.f14973p;
    }

    @Override // oc.q1
    public boolean start() {
        return false;
    }

    @Override // oc.q1
    public s t(u uVar) {
        return e2.f14973p;
    }

    public String toString() {
        return "NonCancellable";
    }

    @Override // oc.q1
    public CancellationException v() {
        throw new IllegalStateException("This job is always active");
    }
}
