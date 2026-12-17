package l5;

import f3.x;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m5.a f13820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f13821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f13822c;

    public /* synthetic */ i(m5.a aVar, x xVar, d dVar, c cVar, e eVar, f fVar, b bVar, k kVar) {
        this(aVar, xVar, dVar, cVar, eVar, fVar, bVar);
    }

    public final m5.a a() {
        return this.f13820a;
    }

    public final b b() {
        return null;
    }

    public final x c() {
        return this.f13821b;
    }

    public final c d() {
        return null;
    }

    public final d e() {
        return this.f13822c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return t.a(this.f13820a, iVar.f13820a) && t.a(this.f13821b, iVar.f13821b) && t.a(this.f13822c, iVar.f13822c) && t.a(null, null) && t.a(null, null) && t.a(null, null) && t.a(null, null);
    }

    public final e f() {
        return null;
    }

    public final f g() {
        return null;
    }

    public int hashCode() {
        int iHashCode = this.f13820a.hashCode() * 31;
        x xVar = this.f13821b;
        int iHashCode2 = (iHashCode + (xVar != null ? xVar.hashCode() : 0)) * 31;
        d dVar = this.f13822c;
        return (iHashCode2 + (dVar != null ? dVar.hashCode() : 0)) * 923521;
    }

    public String toString() {
        return "TextStyle(color=" + this.f13820a + ", fontSize=" + this.f13821b + ", fontWeight=" + this.f13822c + ", fontStyle=" + ((Object) null) + ", textDecoration=" + ((Object) null) + ", textAlign=" + ((Object) null) + ", fontFamily=" + ((Object) null) + ')';
    }

    private i(m5.a aVar, x xVar, d dVar, c cVar, e eVar, f fVar, b bVar) {
        this.f13820a = aVar;
        this.f13821b = xVar;
        this.f13822c = dVar;
    }

    public /* synthetic */ i(m5.a aVar, x xVar, d dVar, c cVar, e eVar, f fVar, b bVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? g.f13805a.a() : aVar, (i10 & 2) != 0 ? null : xVar, (i10 & 4) != 0 ? null : dVar, (i10 & 8) != 0 ? null : cVar, (i10 & 16) != 0 ? null : eVar, (i10 & 32) != 0 ? null : fVar, (i10 & 64) == 0 ? bVar : null, null);
    }
}
