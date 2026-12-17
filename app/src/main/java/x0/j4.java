package x0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import j1.e;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j4 implements e, Iterable, n9.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f22658q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f22660s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f22661t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f22663v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f22664w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private HashMap f22666y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p.f0 f22667z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int[] f22657p = new int[0];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Object[] f22659r = new Object[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Object f22662u = new Object();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ArrayList f22665x = new ArrayList();

    private final b I(int i10) {
        int i11;
        if (this.f22663v) {
            y.t("use active SlotWriter to crate an anchor for location instead");
        }
        if (i10 < 0 || i10 >= (i11 = this.f22658q)) {
            return null;
        }
        return l4.n(this.f22665x, i10, i11);
    }

    public final int A() {
        return this.f22664w;
    }

    public final boolean B() {
        return this.f22663v;
    }

    public final boolean C(int i10, b bVar) {
        if (this.f22663v) {
            y.t("Writer is active");
        }
        if (!(i10 >= 0 && i10 < this.f22658q)) {
            y.t("Invalid group index");
        }
        if (F(bVar)) {
            int iO = l4.o(this.f22657p, i10) + i10;
            int iA = bVar.a();
            if (i10 <= iA && iA < iO) {
                return true;
            }
        }
        return false;
    }

    public final i4 D() {
        if (this.f22663v) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f22661t++;
        return new i4(this);
    }

    public final m4 E() {
        if (this.f22663v) {
            y.t("Cannot start a writer when another writer is pending");
        }
        if (!(this.f22661t <= 0)) {
            y.t("Cannot start a writer when a reader is pending");
        }
        this.f22663v = true;
        this.f22664w++;
        return new m4(this);
    }

    public final boolean F(b bVar) {
        int iS;
        return bVar.b() && (iS = l4.s(this.f22665x, bVar.a(), this.f22658q)) >= 0 && m9.t.a(this.f22665x.get(iS), bVar);
    }

    public final void G(int[] iArr, int i10, Object[] objArr, int i11, ArrayList arrayList, HashMap map, p.f0 f0Var) {
        this.f22657p = iArr;
        this.f22658q = i10;
        this.f22659r = objArr;
        this.f22660s = i11;
        this.f22665x = arrayList;
        this.f22666y = map;
        this.f22667z = f0Var;
    }

    public final __NativeAlias_h1_2c7c1a H(int i10) {
        b bVarI;
        HashMap map = this.f22666y;
        if (map == null || (bVarI = I(i10)) == null) {
            return null;
        }
        return (__NativeAlias_h1_2c7c1a) map.get(bVarI);
    }

    public final b e(int i10) {
        if (this.f22663v) {
            y.t("use active SlotWriter to create an anchor location instead");
        }
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f22658q) {
            z10 = true;
        }
        if (!z10) {
            a3.a("Parameter index is out of range");
        }
        ArrayList arrayList = this.f22665x;
        int iS = l4.s(arrayList, i10, this.f22658q);
        if (iS >= 0) {
            return (b) arrayList.get(iS);
        }
        b bVar = new b(i10);
        arrayList.add(-(iS + 1), bVar);
        return bVar;
    }

    public final int h(b bVar) {
        if (this.f22663v) {
            y.t("Use active SlotWriter to determine anchor location instead");
        }
        if (!bVar.b()) {
            a3.a("Anchor refers to a group that was removed");
        }
        return bVar.a();
    }

    public boolean isEmpty() {
        return this.f22658q == 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new __NativeAlias_f1_2c7c1a(this, 0, this.f22658q);
    }

    public final void j(i4 i4Var, HashMap map) {
        if (!(i4Var.z() == this && this.f22661t > 0)) {
            y.t("Unexpected reader close()");
        }
        this.f22661t--;
        if (map != null) {
            synchronized (this.f22662u) {
                try {
                    HashMap map2 = this.f22666y;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.f22666y = map;
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void m(m4 m4Var, int[] iArr, int i10, Object[] objArr, int i11, ArrayList arrayList, HashMap map, p.f0 f0Var) {
        if (!(m4Var.c0() == this && this.f22663v)) {
            a3.a("Unexpected writer close()");
        }
        this.f22663v = false;
        G(iArr, i10, objArr, i11, arrayList, map, f0Var);
    }

    public final void p() {
        this.f22667z = new p.f0(0, 1, null);
    }

    public final void r() {
        this.f22666y = new HashMap();
    }

    public final boolean s() {
        return this.f22658q > 0 && (this.f22657p[1] & 67108864) != 0;
    }

    public final ArrayList t() {
        return this.f22665x;
    }

    public final p.f0 u() {
        return this.f22667z;
    }

    public final int[] v() {
        return this.f22657p;
    }

    public final int w() {
        return this.f22658q;
    }

    public final Object[] x() {
        return this.f22659r;
    }

    public final int y() {
        return this.f22660s;
    }

    public final HashMap z() {
        return this.f22666y;
    }
}
