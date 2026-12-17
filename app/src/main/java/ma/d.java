package ma;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f14451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f14452c;

    public d(int i10, int i11, int i12) {
        this.f14450a = i10;
        this.f14451b = i11;
        this.f14452c = i12;
    }

    public final int a() {
        return this.f14451b;
    }

    public final int b() {
        return this.f14450a;
    }

    public final int c() {
        return this.f14452c;
    }

    public final boolean d(int i10) {
        return ((i10 >>> this.f14450a) & ((1 << this.f14451b) - 1)) == this.f14452c;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(db.b.d dVar, int i10) {
        this(dVar.f9439a, dVar.f9440b, i10);
        t.e(dVar, "field");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(db.b.C0155b c0155b) {
        this(c0155b, 1);
        t.e(c0155b, "field");
    }
}
