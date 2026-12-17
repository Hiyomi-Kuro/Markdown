package c9;

import l9.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements i.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i.c f7113p;

    public a(i.c cVar) {
        t.e(cVar, "key");
        this.f7113p = cVar;
    }

    @Override // c9.i
    public /* bridge */ i R(i.c cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // c9.i
    public /* bridge */ Object U(Object obj, p pVar) {
        return i.b.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public /* bridge */ i.b c(i.c cVar) {
        return i.b.a.b(this, cVar);
    }

    @Override // c9.i.b
    public i.c getKey() {
        return this.f7113p;
    }

    @Override // c9.i
    public /* bridge */ i y(i iVar) {
        return i.b.a.d(this, iVar);
    }
}
