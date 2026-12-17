package o0;

import d0.__NativeAlias_d2_98c4c2;
import f3.v;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import t2.a0;
import t2.b0;
import t2.r2;
import t2.s2;
import t2.w;
import t2.__NativeAlias_x2_2a5bd0;
import t2.y2;
import t2.z;
import y8.n0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f14823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private __NativeAlias_x2_2a5bd0 f14824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x2.h.b f14825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f14826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14827e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14828f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f14829g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f14830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private f3.e f14831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w f14832j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f14833k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f14834l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f14835m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private z f14836n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v f14837o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f14838p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14839q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f14840r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f14841s;

    public /* synthetic */ g(String str, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12, m9.k kVar) {
        this(str, x2Var, bVar, i10, z10, i11, i12);
    }

    private final void i() {
        this.f14832j = null;
        this.f14836n = null;
        this.f14837o = null;
        this.f14839q = -1;
        this.f14840r = -1;
        this.f14838p = f3.b.f9985b.c(0, 0);
        long j10 = 0;
        this.f14834l = f3.t.c((j10 & 4294967295L) | (j10 << 32));
        this.f14833k = false;
    }

    private final boolean l(long j10, v vVar) {
        z zVar;
        w wVar = this.f14832j;
        if (wVar == null || (zVar = this.f14836n) == null || zVar.a() || vVar != this.f14837o) {
            return true;
        }
        if (f3.b.f(j10, this.f14838p)) {
            return false;
        }
        return f3.b.l(j10) != f3.b.l(this.f14838p) || f3.b.n(j10) != f3.b.n(this.f14838p) || ((float) f3.b.k(j10)) < wVar.a() || wVar.z();
    }

    private final void m(long j10) {
        this.f14841s = j10 | (this.f14841s << 2);
    }

    private final z o(v vVar) {
        z zVarA = this.f14836n;
        if (zVarA == null || vVar != this.f14837o || zVarA.a()) {
            this.f14837o = vVar;
            String str = this.f14823a;
            __NativeAlias_x2_2a5bd0 x2VarD = y2.d(this.f14824b, vVar);
            List listL = u.l();
            f3.e eVar = this.f14831i;
            m9.t.b(eVar);
            zVarA = a0.a(str, x2VarD, listL, eVar, this.f14825c, u.l());
        }
        this.f14836n = zVarA;
        return zVarA;
    }

    private final long r(long j10, v vVar, __NativeAlias_x2_2a5bd0 x2Var) {
        d.a aVar = d.f14793h;
        d dVar = this.f14835m;
        f3.e eVar = this.f14831i;
        m9.t.b(eVar);
        d dVarA = aVar.a(dVar, vVar, x2Var, eVar, this.f14825c);
        this.f14835m = dVarA;
        return dVarA.c(j10, this.f14829g);
    }

    static /* synthetic */ long s(g gVar, long j10, v vVar, __NativeAlias_x2_2a5bd0 x2Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            x2Var = gVar.f14824b;
        }
        return gVar.r(j10, vVar, x2Var);
    }

    public final f3.e a() {
        return this.f14831i;
    }

    public final boolean b() {
        return this.f14833k;
    }

    public final long c() {
        return this.f14834l;
    }

    public final n0 d() {
        z zVar = this.f14836n;
        if (zVar != null) {
            zVar.a();
        }
        return n0.f23721a;
    }

    public final w e() {
        return this.f14832j;
    }

    public final int f(int i10, v vVar) {
        g gVar;
        v vVar2;
        int i11 = this.f14839q;
        int i12 = this.f14840r;
        if (i10 == i11 && i11 != -1) {
            return i12;
        }
        long jA = f3.c.a(0, i10, 0, IntCompanionObject.MAX_VALUE);
        if (this.f14829g > 1) {
            gVar = this;
            vVar2 = vVar;
            jA = s(gVar, jA, vVar2, null, 4, null);
        } else {
            gVar = this;
            vVar2 = vVar;
        }
        int iE = s9.g.e(__NativeAlias_d2_98c4c2.a(g(jA, vVar2).a()), f3.b.m(jA));
        gVar.f14839q = i10;
        gVar.f14840r = iE;
        return iE;
    }

    public final w g(long j10, v vVar) {
        z zVarO = o(vVar);
        return b0.c(zVarO, c.a(j10, this.f14827e, this.f14826d, zVarO.d()), c.b(this.f14827e, this.f14826d, this.f14828f), this.f14826d);
    }

    public final boolean h(long j10, v vVar) {
        g gVar;
        v vVar2;
        m(b.f14788a.a());
        boolean z10 = true;
        if (this.f14829g > 1) {
            gVar = this;
            vVar2 = vVar;
            j10 = s(gVar, j10, vVar2, null, 4, null);
        } else {
            gVar = this;
            vVar2 = vVar;
        }
        boolean z11 = false;
        if (l(j10, vVar2)) {
            w wVarG = g(j10, vVar2);
            gVar.f14838p = j10;
            long jD = f3.c.d(j10, f3.t.c((((long) __NativeAlias_d2_98c4c2.a(wVarG.c())) << 32) | (((long) __NativeAlias_d2_98c4c2.a(wVarG.a())) & 4294967295L)));
            gVar.f14834l = jD;
            if (!e3.w.g(gVar.f14826d, e3.w.f9661a.e()) && (((int) (jD >> 32)) < wVarG.c() || ((int) (jD & 4294967295L)) < wVarG.a())) {
                z11 = true;
            }
            gVar.f14833k = z11;
            gVar.f14832j = wVarG;
            return true;
        }
        if (!f3.b.f(j10, gVar.f14838p)) {
            w wVar = gVar.f14832j;
            m9.t.b(wVar);
            long jD2 = f3.c.d(j10, f3.t.c((((long) __NativeAlias_d2_98c4c2.a(Math.min(wVar.d(), wVar.c()))) << 32) | (((long) __NativeAlias_d2_98c4c2.a(wVar.a())) & 4294967295L)));
            gVar.f14834l = jD2;
            if (e3.w.g(gVar.f14826d, e3.w.f9661a.e()) || (((int) (jD2 >> 32)) >= wVar.c() && ((int) (4294967295L & jD2)) >= wVar.a())) {
                z10 = false;
            }
            gVar.f14833k = z10;
            gVar.f14838p = j10;
        }
        return false;
    }

    public final int j(v vVar) {
        return __NativeAlias_d2_98c4c2.a(o(vVar).d());
    }

    public final int k(v vVar) {
        return __NativeAlias_d2_98c4c2.a(o(vVar).b());
    }

    public final void n(f3.e eVar) {
        f3.e eVar2 = this.f14831i;
        long jD = eVar != null ? a.d(eVar) : a.f14786a.a();
        if (eVar2 == null) {
            this.f14831i = eVar;
            this.f14830h = jD;
        } else if (eVar == null || !a.e(this.f14830h, jD)) {
            this.f14831i = eVar;
            this.f14830h = jD;
            m(b.f14788a.b());
            i();
        }
    }

    public final s2 p(__NativeAlias_x2_2a5bd0 x2Var) {
        f3.e eVar;
        v vVar = this.f14837o;
        if (vVar == null || (eVar = this.f14831i) == null) {
            return null;
        }
        t2.e eVar2 = new t2.e(this.f14823a, null, 2, null);
        if (this.f14832j == null || this.f14836n == null) {
            return null;
        }
        long jB = f3.b.b(this.f14838p & (-8589934589L));
        return new s2(new r2(eVar2, x2Var, u.l(), this.f14828f, this.f14827e, this.f14826d, eVar, vVar, this.f14825c, jB, (m9.k) null), new t2.n(new t2.q(eVar2, x2Var, u.l(), eVar, this.f14825c), jB, this.f14828f, this.f14826d, null), this.f14834l, null);
    }

    public final void q(String str, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12) {
        this.f14823a = str;
        this.f14824b = x2Var;
        this.f14825c = bVar;
        this.f14826d = i10;
        this.f14827e = z10;
        this.f14828f = i11;
        this.f14829g = i12;
        m(b.f14788a.c());
        i();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ParagraphLayoutCache(paragraph=");
        sb2.append(this.f14832j != null ? "<paragraph>" : "null");
        sb2.append(", lastDensity=");
        sb2.append((Object) a.h(this.f14830h));
        sb2.append(", history=");
        sb2.append(this.f14841s);
        sb2.append(", constraints=$)");
        return sb2.toString();
    }

    private g(String str, __NativeAlias_x2_2a5bd0 x2Var, x2.h.b bVar, int i10, boolean z10, int i11, int i12) {
        this.f14823a = str;
        this.f14824b = x2Var;
        this.f14825c = bVar;
        this.f14826d = i10;
        this.f14827e = z10;
        this.f14828f = i11;
        this.f14829g = i12;
        this.f14830h = a.f14786a.a();
        long j10 = 0;
        this.f14834l = f3.t.c((j10 & 4294967295L) | (j10 << 32));
        this.f14838p = f3.b.f9985b.c(0, 0);
        this.f14839q = -1;
        this.f14840r = -1;
    }
}
