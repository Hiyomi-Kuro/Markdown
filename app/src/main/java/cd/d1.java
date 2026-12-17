package cd;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d1 implements ad.f, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7261a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f7262b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f7265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List[] f7266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List f7267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean[] f7268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map f7269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y8.o f7270j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y8.o f7271k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final y8.o f7272l;

    public d1(String str, a0 a0Var, int i10) {
        m9.t.e(str, "serialName");
        this.f7261a = str;
        this.f7262b = a0Var;
        this.f7263c = i10;
        this.f7264d = -1;
        String[] strArr = new String[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            strArr[i11] = "[UNINITIALIZED]";
        }
        this.f7265e = strArr;
        int i12 = this.f7263c;
        this.f7266f = new List[i12];
        this.f7268h = new boolean[i12];
        this.f7269i = z8.p0.i();
        y8.s sVar = y8.s.PUBLICATION;
        this.f7270j = y8.p.b(sVar, new l9.a() { // from class: cd.a1
            @Override // l9.a
            public final Object b() {
                return d1.h(d1.this);
            }
        });
        this.f7271k = y8.p.b(sVar, new l9.a() { // from class: cd.b1
            @Override // l9.a
            public final Object b() {
                return d1.v(d1.this);
            }
        });
        this.f7272l = y8.p.b(sVar, new l9.a() { // from class: cd.c1
            @Override // l9.a
            public final Object b() {
                return Integer.valueOf(d1.e(d1.this));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(d1 d1Var) {
        return f1.b(d1Var, d1Var.j());
    }

    private final Map g() {
        HashMap map = new HashMap();
        int length = this.f7265e.length;
        for (int i10 = 0; i10 < length; i10++) {
            map.put(this.f7265e[i10], Integer.valueOf(i10));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yc.b[] h(d1 d1Var) {
        yc.b[] bVarArrC;
        a0 a0Var = d1Var.f7262b;
        return (a0Var == null || (bVarArrC = a0Var.c()) == null) ? g1.f7286a : bVarArrC;
    }

    private final yc.b[] i() {
        return (yc.b[]) this.f7270j.getValue();
    }

    private final int l() {
        return ((Number) this.f7272l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ad.f[] v(d1 d1Var) {
        ArrayList arrayList;
        yc.b[] bVarArrB;
        a0 a0Var = d1Var.f7262b;
        if (a0Var == null || (bVarArrB = a0Var.b()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(bVarArrB.length);
            for (yc.b bVar : bVarArrB) {
                arrayList.add(bVar.a());
            }
        }
        return y0.b(arrayList);
    }

    @Override // cd.l
    public Set a() {
        return this.f7269i.keySet();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d1)) {
            return false;
        }
        ad.f fVar = (ad.f) obj;
        if (!m9.t.a(n(), fVar.n()) || !Arrays.equals(j(), ((d1) obj).j()) || q() != fVar.q()) {
            return false;
        }
        int iQ = q();
        for (int i10 = 0; i10 < iQ; i10++) {
            if (!m9.t.a(t(i10).n(), fVar.t(i10).n()) || !m9.t.a(t(i10).k(), fVar.t(i10).k())) {
                return false;
            }
        }
        return true;
    }

    public final void f(String str, boolean z10) {
        m9.t.e(str, "name");
        String[] strArr = this.f7265e;
        int i10 = this.f7264d + 1;
        this.f7264d = i10;
        strArr[i10] = str;
        this.f7268h[i10] = z10;
        this.f7266f[i10] = null;
        if (i10 == this.f7263c - 1) {
            this.f7269i = g();
        }
    }

    @Override // ad.f
    public List getAnnotations() {
        List list = this.f7267g;
        return list == null ? z8.u.l() : list;
    }

    public int hashCode() {
        return l();
    }

    public final ad.f[] j() {
        return (ad.f[]) this.f7271k.getValue();
    }

    @Override // ad.f
    public ad.l k() {
        return ad.m.a.f1025a;
    }

    @Override // ad.f
    public /* synthetic */ boolean m() {
        return ad.e.b(this);
    }

    @Override // ad.f
    public String n() {
        return this.f7261a;
    }

    @Override // ad.f
    public /* synthetic */ boolean o() {
        return ad.e.c(this);
    }

    @Override // ad.f
    public int p(String str) {
        m9.t.e(str, "name");
        Integer num = (Integer) this.f7269i.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // ad.f
    public final int q() {
        return this.f7263c;
    }

    @Override // ad.f
    public String r(int i10) {
        return this.f7265e[i10];
    }

    @Override // ad.f
    public List s(int i10) {
        List list = this.f7266f[i10];
        return list == null ? z8.u.l() : list;
    }

    @Override // ad.f
    public ad.f t(int i10) {
        return i()[i10].a();
    }

    public String toString() {
        return f1.c(this);
    }

    @Override // ad.f
    public boolean u(int i10) {
        return this.f7268h[i10];
    }
}
