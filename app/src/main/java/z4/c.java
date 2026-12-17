package z4;

import l9.l;
import m9.k;
import y4.o;
import y4.p;
import y4.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements p.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z4.a f24300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24301c;

    public c(z4.a aVar, int i10) {
        this.f24300b = aVar;
        this.f24301c = i10;
    }

    @Override // y4.p
    public /* synthetic */ boolean a(l lVar) {
        return q.a(this, lVar);
    }

    @Override // y4.p
    public /* synthetic */ Object b(Object obj, l9.p pVar) {
        return q.c(this, obj, pVar);
    }

    @Override // y4.p
    public /* synthetic */ boolean c(l lVar) {
        return q.b(this, lVar);
    }

    @Override // y4.p
    public /* synthetic */ p d(p pVar) {
        return o.a(this, pVar);
    }

    public final z4.a e() {
        return this.f24300b;
    }

    public final int f() {
        return this.f24301c;
    }

    public String toString() {
        return "ActionModifier(action=" + this.f24300b + ", rippleOverride=" + this.f24301c + ')';
    }

    public /* synthetic */ c(z4.a aVar, int i10, int i11, k kVar) {
        this(aVar, (i11 & 2) != 0 ? 0 : i10);
    }
}
