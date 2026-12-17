package ub;

import ca.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db.d f20460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final bb.c f20461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final db.a f20462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g1 f20463d;

    public i(db.d dVar, bb.c cVar, db.a aVar, g1 g1Var) {
        m9.t.e(dVar, "nameResolver");
        m9.t.e(cVar, "classProto");
        m9.t.e(aVar, "metadataVersion");
        m9.t.e(g1Var, "sourceElement");
        this.f20460a = dVar;
        this.f20461b = cVar;
        this.f20462c = aVar;
        this.f20463d = g1Var;
    }

    public final db.d a() {
        return this.f20460a;
    }

    public final bb.c b() {
        return this.f20461b;
    }

    public final db.a c() {
        return this.f20462c;
    }

    public final g1 d() {
        return this.f20463d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return m9.t.a(this.f20460a, iVar.f20460a) && m9.t.a(this.f20461b, iVar.f20461b) && m9.t.a(this.f20462c, iVar.f20462c) && m9.t.a(this.f20463d, iVar.f20463d);
    }

    public int hashCode() {
        return (((((this.f20460a.hashCode() * 31) + this.f20461b.hashCode()) * 31) + this.f20462c.hashCode()) * 31) + this.f20463d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f20460a + ", classProto=" + this.f20461b + ", metadataVersion=" + this.f20462c + ", sourceElement=" + this.f20463d + ')';
    }
}
