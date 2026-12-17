package vc;

import oc.i1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends i1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f20929s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f20930t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final long f20931u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final String f20932v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private vc.a f20933w;

    public f(int i10, int i11, long j10, String str) {
        this.f20929s = i10;
        this.f20930t = i11;
        this.f20931u = j10;
        this.f20932v = str;
        this.f20933w = e0();
    }

    private final vc.a e0() {
        return new vc.a(this.f20929s, this.f20930t, this.f20931u, this.f20932v);
    }

    @Override // oc.f0
    public void a0(c9.i iVar, Runnable runnable) {
        vc.a.l(this.f20933w, runnable, null, false, 6, null);
    }

    @Override // oc.f0
    public void b0(c9.i iVar, Runnable runnable) {
        vc.a.l(this.f20933w, runnable, null, true, 2, null);
    }

    public final void f0(Runnable runnable, i iVar, boolean z10) {
        this.f20933w.i(runnable, iVar, z10);
    }
}
