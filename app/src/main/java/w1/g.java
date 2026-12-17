package w1;

import java.util.List;
import m9.t;
import m9.v;
import r1.d1;
import r1.j3;
import r1.m3;
import r1.t0;
import r1.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d1 f21903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f21904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f21905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f21907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f21908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d1 f21909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f21910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f21911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f21912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f21913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f21914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f21915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f21916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f21918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private t1.m f21919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j3 f21920t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private j3 f21921u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final y8.o f21922v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f21923q = new a();

        a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m3 b() {
            return t0.a();
        }
    }

    public g() {
        super(null);
        this.f21902b = "";
        this.f21904d = 1.0f;
        this.f21905e = o.d();
        this.f21906f = o.a();
        this.f21907g = 1.0f;
        this.f21910j = o.b();
        this.f21911k = o.c();
        this.f21912l = 4.0f;
        this.f21914n = 1.0f;
        this.f21916p = true;
        this.f21917q = true;
        j3 j3VarA = u0.a();
        this.f21920t = j3VarA;
        this.f21921u = j3VarA;
        this.f21922v = y8.p.b(y8.s.NONE, a.f21923q);
    }

    private final m3 f() {
        return (m3) this.f21922v.getValue();
    }

    private final void v() {
        k.c(this.f21905e, this.f21920t);
        w();
    }

    private final void w() {
        if (this.f21913m == 0.0f && this.f21914n == 1.0f) {
            this.f21921u = this.f21920t;
            return;
        }
        if (t.a(this.f21921u, this.f21920t)) {
            this.f21921u = u0.a();
        } else {
            int iH = this.f21921u.h();
            this.f21921u.l();
            this.f21921u.f(iH);
        }
        f().b(this.f21920t, false);
        float fC = f().c();
        float f10 = this.f21913m;
        float f11 = this.f21915o;
        float f12 = ((f10 + f11) % 1.0f) * fC;
        float f13 = ((this.f21914n + f11) % 1.0f) * fC;
        if (f12 <= f13) {
            f().a(f12, f13, this.f21921u, true);
        } else {
            f().a(f12, fC, this.f21921u, true);
            f().a(0.0f, f13, this.f21921u, true);
        }
    }

    @Override // w1.l
    public void a(t1.g gVar) {
        t1.m mVar;
        if (this.f21916p) {
            v();
        } else if (this.f21918r) {
            w();
        }
        this.f21916p = false;
        this.f21918r = false;
        d1 d1Var = this.f21903c;
        if (d1Var != null) {
            t1.f.i(gVar, this.f21921u, d1Var, this.f21904d, null, null, 0, 56, null);
        }
        d1 d1Var2 = this.f21909i;
        if (d1Var2 != null) {
            t1.m mVar2 = this.f21919s;
            if (this.f21917q || mVar2 == null) {
                t1.m mVar3 = new t1.m(this.f21908h, this.f21912l, this.f21910j, this.f21911k, null, 16, null);
                this.f21919s = mVar3;
                this.f21917q = false;
                mVar = mVar3;
            } else {
                mVar = mVar2;
            }
            t1.f.i(gVar, this.f21921u, d1Var2, this.f21907g, mVar, null, 0, 48, null);
        }
    }

    public final d1 e() {
        return this.f21903c;
    }

    public final d1 g() {
        return this.f21909i;
    }

    public final void h(d1 d1Var) {
        this.f21903c = d1Var;
        c();
    }

    public final void i(float f10) {
        this.f21904d = f10;
        c();
    }

    public final void j(String str) {
        this.f21902b = str;
        c();
    }

    public final void k(List list) {
        this.f21905e = list;
        this.f21916p = true;
        c();
    }

    public final void l(int i10) {
        this.f21906f = i10;
        this.f21921u.f(i10);
        c();
    }

    public final void m(d1 d1Var) {
        this.f21909i = d1Var;
        c();
    }

    public final void n(float f10) {
        this.f21907g = f10;
        c();
    }

    public final void o(int i10) {
        this.f21910j = i10;
        this.f21917q = true;
        c();
    }

    public final void p(int i10) {
        this.f21911k = i10;
        this.f21917q = true;
        c();
    }

    public final void q(float f10) {
        this.f21912l = f10;
        this.f21917q = true;
        c();
    }

    public final void r(float f10) {
        this.f21908h = f10;
        this.f21917q = true;
        c();
    }

    public final void s(float f10) {
        this.f21914n = f10;
        this.f21918r = true;
        c();
    }

    public final void t(float f10) {
        this.f21915o = f10;
        this.f21918r = true;
        c();
    }

    public String toString() {
        return this.f21920t.toString();
    }

    public final void u(float f10) {
        this.f21913m = f10;
        this.f21918r = true;
        c();
    }
}
