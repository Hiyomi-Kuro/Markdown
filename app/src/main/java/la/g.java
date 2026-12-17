package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14009b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f14016i;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f14021n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v f14022o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f14026s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f14010c = new ArrayList(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f14011d = new ArrayList(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f14012e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f14013f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f14014g = new ArrayList(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f14015h = new ArrayList(1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f14017j = new ArrayList(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f14018k = new ArrayList(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f14019l = new ArrayList(0);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f14020m = new ArrayList(0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f14023p = new ArrayList(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f14024q = new ArrayList(0);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f14025r = new ArrayList(0);

    public g() {
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((na.n) it.next()).j());
        }
        this.f14026s = arrayList;
    }

    @Override // la.l
    public List a() {
        return this.f14013f;
    }

    @Override // la.l
    public List b() {
        return this.f14012e;
    }

    @Override // la.l
    public List c() {
        return this.f14014g;
    }

    public final List d() {
        return this.f14023p;
    }

    public final List e() {
        return this.f14015h;
    }

    public final List f() {
        return this.f14024q;
    }

    public final List g() {
        return this.f14018k;
    }

    public final List h() {
        return this.f14026s;
    }

    public final int i() {
        return this.f14008a;
    }

    public final v j() {
        return this.f14022o;
    }

    public final List k() {
        return this.f14019l;
    }

    public final String l() {
        String str = this.f14009b;
        if (str != null) {
            return str;
        }
        m9.t.r("name");
        return null;
    }

    public final List m() {
        return this.f14017j;
    }

    public final List n() {
        return this.f14020m;
    }

    public final List o() {
        return this.f14011d;
    }

    public final List p() {
        return this.f14010c;
    }

    public final List q() {
        return this.f14025r;
    }

    public final void r(String str) {
        this.f14016i = str;
    }

    public final void s(int i10) {
        this.f14008a = i10;
    }

    public final void t(String str) {
        this.f14021n = str;
    }

    public final void u(v vVar) {
        this.f14022o = vVar;
    }

    public final void v(String str) {
        m9.t.e(str, "<set-?>");
        this.f14009b = str;
    }
}
