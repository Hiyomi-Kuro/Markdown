package i5;

import l9.l;
import m9.t;
import y4.o;
import y4.p;
import y4.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i5.a f11924b;

    public b(i5.a aVar) {
        this.f11924b = aVar;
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

    public final i5.a e() {
        return this.f11924b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i5.b) && t.a(this.f11924b, ((i5.b) obj).f11924b);
    }

    public int hashCode() {
        return this.f11924b.hashCode();
    }

    public String toString() {
        return "SemanticsModifier(configuration=" + this.f11924b + ')';
    }
}
