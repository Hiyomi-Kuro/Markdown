package la;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f14092s = {p0.e(new m9.a0(t.class, "_hasSetter", "get_hasSetter()Z", 0)), p0.e(new m9.a0(t.class, "_hasGetter", "get_hasGetter()Z", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ma.a f14095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ma.a f14096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u f14097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u f14098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f14099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private v f14100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f14101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f14102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List f14103k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private z f14104l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public v f14105m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final List f14106n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final List f14107o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f14108p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f14109q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f14110r;

    public t(int i10, String str, int i11, int i12) {
        m9.t.e(str, "name");
        this.f14093a = i10;
        this.f14094b = str;
        db.b.C0155b c0155b = db.b.C;
        m9.t.d(c0155b, "HAS_SETTER");
        this.f14095c = ma.c.g(new ma.d(c0155b));
        db.b.C0155b c0155b2 = db.b.B;
        m9.t.d(c0155b2, "HAS_GETTER");
        this.f14096d = ma.c.g(new ma.d(c0155b2));
        u uVar = new u(i11);
        q(true);
        this.f14097e = uVar;
        this.f14098f = l() ? new u(i12) : null;
        this.f14099g = new ArrayList(0);
        this.f14101i = new ArrayList(0);
        this.f14102j = new ArrayList(0);
        this.f14103k = new ArrayList();
        this.f14106n = new ArrayList(0);
        this.f14107o = new ArrayList(0);
        this.f14108p = new ArrayList(0);
        this.f14109q = new ArrayList(0);
        List listC = na.n.f14746a.c();
        ArrayList arrayList = new ArrayList(z8.u.w(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(((na.n) it.next()).c());
        }
        this.f14110r = arrayList;
    }

    private final boolean l() {
        return this.f14095c.a(this, f14092s[0]);
    }

    private final void q(boolean z10) {
        this.f14096d.b(this, f14092s[1], z10);
    }

    public final List a() {
        return this.f14107o;
    }

    public final List b() {
        return this.f14108p;
    }

    public final List c() {
        return this.f14103k;
    }

    public final List d() {
        return this.f14109q;
    }

    public final List e() {
        return this.f14101i;
    }

    public final List f() {
        return this.f14110r;
    }

    public final int g() {
        return this.f14093a;
    }

    public final u h() {
        return this.f14097e;
    }

    public final u i() {
        return this.f14098f;
    }

    public final List j() {
        return this.f14099g;
    }

    public final List k() {
        return this.f14106n;
    }

    public final void m(int i10) {
        this.f14093a = i10;
    }

    public final void n(v vVar) {
        this.f14100h = vVar;
    }

    public final void o(v vVar) {
        m9.t.e(vVar, "<set-?>");
        this.f14105m = vVar;
    }

    public final void p(z zVar) {
        this.f14104l = zVar;
    }
}
