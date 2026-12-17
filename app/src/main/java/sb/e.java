package sb;

import m9.t;
import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class e implements g, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca.e f18319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f18320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ca.e f18321c;

    public e(ca.e eVar, e eVar2) {
        t.e(eVar, "classDescriptor");
        this.f18319a = eVar;
        this.f18320b = eVar2 == null ? this : eVar2;
        this.f18321c = eVar;
    }

    @Override // sb.g
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c1 getType() {
        c1 c1VarW = this.f18319a.w();
        t.d(c1VarW, "getDefaultType(...)");
        return c1VarW;
    }

    public boolean equals(Object obj) {
        ca.e eVar = this.f18319a;
        e eVar2 = obj instanceof e ? (e) obj : null;
        return t.a(eVar, eVar2 != null ? eVar2.f18319a : null);
    }

    public int hashCode() {
        return this.f18319a.hashCode();
    }

    public String toString() {
        return "Class{" + getType() + '}';
    }

    @Override // sb.h
    public final ca.e v() {
        return this.f18319a;
    }
}
