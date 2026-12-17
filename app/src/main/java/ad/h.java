package ad;

import cd.f1;
import cd.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import m9.t;
import y8.c0;
import y8.o;
import y8.p;
import z8.l0;
import z8.n;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements f, cd.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f1009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f1011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f1012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f1013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f[] f1014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List[] f1015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean[] f1016i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map f1017j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f[] f1018k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o f1019l;

    public h(String str, l lVar, int i10, List list, a aVar) {
        t.e(str, "serialName");
        t.e(lVar, "kind");
        t.e(list, "typeParameters");
        t.e(aVar, "builder");
        this.f1008a = str;
        this.f1009b = lVar;
        this.f1010c = i10;
        this.f1011d = aVar.c();
        this.f1012e = u.H0(aVar.f());
        String[] strArr = (String[]) aVar.f().toArray(new String[0]);
        this.f1013f = strArr;
        this.f1014g = y0.b(aVar.e());
        this.f1015h = (List[]) aVar.d().toArray(new List[0]);
        this.f1016i = u.F0(aVar.g());
        Iterable<l0> iterableO0 = n.O0(strArr);
        ArrayList arrayList = new ArrayList(u.w(iterableO0, 10));
        for (l0 l0Var : iterableO0) {
            arrayList.add(c0.a(l0Var.d(), Integer.valueOf(l0Var.c())));
        }
        this.f1017j = p0.r(arrayList);
        this.f1018k = y0.b(list);
        this.f1019l = p.a(new l9.a() { // from class: ad.g
            @Override // l9.a
            public final Object b() {
                return Integer.valueOf(h.c(h.this));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(h hVar) {
        return f1.b(hVar, hVar.f1018k);
    }

    private final int d() {
        return ((Number) this.f1019l.getValue()).intValue();
    }

    @Override // cd.l
    public Set a() {
        return this.f1012e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        f fVar = (f) obj;
        if (!t.a(n(), fVar.n()) || !Arrays.equals(this.f1018k, ((h) obj).f1018k) || q() != fVar.q()) {
            return false;
        }
        int iQ = q();
        for (int i10 = 0; i10 < iQ; i10++) {
            if (!t.a(t(i10).n(), fVar.t(i10).n()) || !t.a(t(i10).k(), fVar.t(i10).k())) {
                return false;
            }
        }
        return true;
    }

    @Override // ad.f
    public List getAnnotations() {
        return this.f1011d;
    }

    public int hashCode() {
        return d();
    }

    @Override // ad.f
    public l k() {
        return this.f1009b;
    }

    @Override // ad.f
    public /* synthetic */ boolean m() {
        return e.b(this);
    }

    @Override // ad.f
    public String n() {
        return this.f1008a;
    }

    @Override // ad.f
    public /* synthetic */ boolean o() {
        return e.c(this);
    }

    @Override // ad.f
    public int p(String str) {
        t.e(str, "name");
        Integer num = (Integer) this.f1017j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // ad.f
    public int q() {
        return this.f1010c;
    }

    @Override // ad.f
    public String r(int i10) {
        return this.f1013f[i10];
    }

    @Override // ad.f
    public List s(int i10) {
        return this.f1015h[i10];
    }

    @Override // ad.f
    public f t(int i10) {
        return this.f1014g[i10];
    }

    public String toString() {
        return f1.c(this);
    }

    @Override // ad.f
    public boolean u(int i10) {
        return this.f1016i[i10];
    }
}
