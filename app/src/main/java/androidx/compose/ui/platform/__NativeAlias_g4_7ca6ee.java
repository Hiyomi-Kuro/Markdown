package androidx.compose.ui.platform;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_g4_7ca6ee implements j2.__NativeAlias_u1_bf2635 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f2873p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f2874q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Float f2875r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Float f2876s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private q2.h f2877t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private q2.h f2878u;

    public __NativeAlias_g4_7ca6ee(int i10, List list, Float f10, Float f11, q2.h hVar, q2.h hVar2) {
        this.f2873p = i10;
        this.f2874q = list;
        this.f2875r = f10;
        this.f2876s = f11;
        this.f2877t = hVar;
        this.f2878u = hVar2;
    }

    public final q2.h a() {
        return this.f2877t;
    }

    public final Float b() {
        return this.f2875r;
    }

    public final Float c() {
        return this.f2876s;
    }

    @Override // j2.u1
    public boolean c0() {
        return this.f2874q.contains(this);
    }

    public final int d() {
        return this.f2873p;
    }

    public final q2.h e() {
        return this.f2878u;
    }

    public final void f(q2.h hVar) {
        this.f2877t = hVar;
    }

    public final void g(Float f10) {
        this.f2875r = f10;
    }

    public final void h(Float f10) {
        this.f2876s = f10;
    }

    public final void i(q2.h hVar) {
        this.f2878u = hVar;
    }
}
