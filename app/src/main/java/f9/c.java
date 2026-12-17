package f9;

import java.io.Serializable;
import m9.t;
import z8.d;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c extends d implements a, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Enum[] f10320q;

    public c(Enum[] enumArr) {
        t.e(enumArr, "entries");
        this.f10320q = enumArr;
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return m((Enum) obj);
        }
        return false;
    }

    @Override // z8.b
    public int h() {
        return this.f10320q.length;
    }

    @Override // z8.d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return r((Enum) obj);
        }
        return -1;
    }

    @Override // z8.d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return s((Enum) obj);
        }
        return -1;
    }

    public boolean m(Enum r10) {
        t.e(r10, "element");
        return ((Enum) n.X(this.f10320q, r10.ordinal())) == r10;
    }

    @Override // z8.d, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Enum get(int i10) {
        d.f24319p.b(i10, this.f10320q.length);
        return this.f10320q[i10];
    }

    public int r(Enum r10) {
        t.e(r10, "element");
        int iOrdinal = r10.ordinal();
        if (((Enum) n.X(this.f10320q, iOrdinal)) == r10) {
            return iOrdinal;
        }
        return -1;
    }

    public int s(Enum r10) {
        t.e(r10, "element");
        return r(r10);
    }
}
