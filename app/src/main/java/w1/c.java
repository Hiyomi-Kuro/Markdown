package w1;

import java.util.ArrayList;
import java.util.List;
import m9.v;
import r1.c3;
import r1.d1;
import r1.j3;
import r1.o1;
import r1.u0;
import r1.w3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f21848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f21849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f21850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f21851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f21852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j3 f21854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private l9.l f21855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l9.l f21856j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f21857k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f21858l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f21859m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f21860n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f21861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f21862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f21863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f21864r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f21865s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends v implements l9.l {
        a() {
            super(1);
        }

        public final void a(l lVar) {
            c.this.n(lVar);
            l9.l lVarB = c.this.b();
            if (lVarB != null) {
                lVarB.m(lVar);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((l) obj);
            return n0.f23721a;
        }
    }

    public c() {
        super(null);
        this.f21849c = new ArrayList();
        this.f21850d = true;
        this.f21851e = o1.f17182b.e();
        this.f21852f = o.d();
        this.f21853g = true;
        this.f21856j = new a();
        this.f21857k = "";
        this.f21861o = 1.0f;
        this.f21862p = 1.0f;
        this.f21865s = true;
    }

    private final boolean h() {
        return !this.f21852f.isEmpty();
    }

    private final void k() {
        this.f21850d = false;
        this.f21851e = o1.f17182b.e();
    }

    private final void l(d1 d1Var) {
        if (this.f21850d && d1Var != null) {
            if (d1Var instanceof w3) {
                m(((w3) d1Var).b());
            } else {
                k();
            }
        }
    }

    private final void m(long j10) {
        if (this.f21850d && j10 != 16) {
            long j11 = this.f21851e;
            if (j11 == 16) {
                this.f21851e = j10;
            } else {
                if (o.e(j11, j10)) {
                    return;
                }
                k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(l lVar) {
        if (lVar instanceof g) {
            g gVar = (g) lVar;
            l(gVar.e());
            l(gVar.g());
        } else if (lVar instanceof c) {
            c cVar = (c) lVar;
            if (cVar.f21850d && this.f21850d) {
                m(cVar.f21851e);
            } else {
                k();
            }
        }
    }

    private final void x() {
        if (h()) {
            j3 j3VarA = this.f21854h;
            if (j3VarA == null) {
                j3VarA = u0.a();
                this.f21854h = j3VarA;
            }
            k.c(this.f21852f, j3VarA);
        }
    }

    private final void y() {
        float[] fArrC = this.f21848b;
        if (fArrC == null) {
            fArrC = c3.c(null, 1, null);
            this.f21848b = fArrC;
        } else {
            c3.h(fArrC);
        }
        float[] fArr = fArrC;
        c3.o(fArr, this.f21859m + this.f21863q, this.f21860n + this.f21864r, 0.0f, 4, null);
        c3.j(fArr, this.f21858l);
        c3.k(fArr, this.f21861o, this.f21862p, 1.0f);
        c3.o(fArr, -this.f21859m, -this.f21860n, 0.0f, 4, null);
    }

    @Override // w1.l
    public void a(t1.g gVar) {
        if (this.f21865s) {
            y();
            this.f21865s = false;
        }
        if (this.f21853g) {
            x();
            this.f21853g = false;
        }
        t1.d dVarU0 = gVar.U0();
        long jC = dVarU0.c();
        dVarU0.i().i();
        try {
            t1.j jVarF = dVarU0.f();
            float[] fArr = this.f21848b;
            if (fArr != null) {
                jVarF.a(c3.a(fArr).p());
            }
            j3 j3Var = this.f21854h;
            if (h() && j3Var != null) {
                t1.i.a(jVarF, j3Var, 0, 2, null);
            }
            List list = this.f21849c;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((l) list.get(i10)).a(gVar);
            }
        } finally {
            dVarU0.i().q();
            dVarU0.g(jC);
        }
    }

    @Override // w1.l
    public l9.l b() {
        return this.f21855i;
    }

    @Override // w1.l
    public void d(l9.l lVar) {
        this.f21855i = lVar;
    }

    public final int f() {
        return this.f21849c.size();
    }

    public final long g() {
        return this.f21851e;
    }

    public final void i(int i10, l lVar) {
        if (i10 < f()) {
            this.f21849c.set(i10, lVar);
        } else {
            this.f21849c.add(lVar);
        }
        n(lVar);
        lVar.d(this.f21856j);
        c();
    }

    public final boolean j() {
        return this.f21850d;
    }

    public final void o(List list) {
        this.f21852f = list;
        this.f21853g = true;
        c();
    }

    public final void p(String str) {
        this.f21857k = str;
        c();
    }

    public final void q(float f10) {
        this.f21859m = f10;
        this.f21865s = true;
        c();
    }

    public final void r(float f10) {
        this.f21860n = f10;
        this.f21865s = true;
        c();
    }

    public final void s(float f10) {
        this.f21858l = f10;
        this.f21865s = true;
        c();
    }

    public final void t(float f10) {
        this.f21861o = f10;
        this.f21865s = true;
        c();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VGroup: ");
        sb2.append(this.f21857k);
        List list = this.f21849c;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            l lVar = (l) list.get(i10);
            sb2.append("\t");
            sb2.append(lVar.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public final void u(float f10) {
        this.f21862p = f10;
        this.f21865s = true;
        c();
    }

    public final void v(float f10) {
        this.f21863q = f10;
        this.f21865s = true;
        c();
    }

    public final void w(float f10) {
        this.f21864r = f10;
        this.f21865s = true;
        c();
    }
}
