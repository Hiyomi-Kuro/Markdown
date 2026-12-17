package oc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14940b = AtomicIntegerFieldUpdater.newUpdater(a0.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f14941a;

    public a0(Throwable th, boolean z10) {
        this.f14941a = th;
        this._handled$volatile = z10 ? 1 : 0;
    }

    public final boolean a() {
        return f14940b.get(this) != 0;
    }

    public final boolean c() {
        return f14940b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return n0.a(this) + '[' + this.f14941a + ']';
    }

    public /* synthetic */ a0(Throwable th, boolean z10, int i10, m9.k kVar) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
