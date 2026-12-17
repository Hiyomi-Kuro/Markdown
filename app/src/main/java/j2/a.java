package j2;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f12339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f12342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f12346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f12347i;

    /* JADX INFO: renamed from: j2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0228a extends m9.v implements l9.l {
        final a q;

        C0228a(a aVar) {
            super(1);
            this.q = aVar;
        }

        public final void a(b bVar) {
            if (bVar.u()) {
                if (bVar.h().g()) {
                    bVar.f0();
                }
                Map map = bVar.h().f12347i;
                a aVar = this.q;
                for (Object entryObject : map.entrySet()) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    aVar.c((h2.a) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.L());
                }
                __NativeAlias_h1_bf2635 h1VarY2 = bVar.L().y2();
                m9.t.b(h1VarY2);
                while (!m9.t.a(h1VarY2, this.q.f().L())) {
                    Set<h2.a> setKeySet = this.q.e(h1VarY2).keySet();
                    a aVar2 = this.q;
                    for (h2.a aVar3 : setKeySet) {
                        aVar2.c(aVar3, aVar2.i(h1VarY2, aVar3), h1VarY2);
                    }
                    h1VarY2 = h1VarY2.y2();
                    m9.t.b(h1VarY2);
                }
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((b) obj);
            return y8.n0.f23721a;
        }
    }

    public /* synthetic */ a(b bVar, m9.k kVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(h2.a aVar, int i10, __NativeAlias_h1_bf2635 h1Var) {
        float f10 = i10;
        long jE = q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
        while (true) {
            jE = d(h1Var, jE);
            h1Var = h1Var.y2();
            m9.t.b(h1Var);
            if (m9.t.a(h1Var, this.f12339a.L())) {
                break;
            } else if (e(h1Var).containsKey(aVar)) {
                float fI = i(h1Var, aVar);
                jE = q1.e.e((((long) Float.floatToRawIntBits(fI)) << 32) | (((long) Float.floatToRawIntBits(fI)) & 4294967295L));
            }
        }
        int iRound = Math.round(aVar instanceof h2.k ? Float.intBitsToFloat((int) (jE & 4294967295L)) : Float.intBitsToFloat((int) (jE >> 32)));
        Map map = this.f12347i;
        if (map.containsKey(aVar)) {
            iRound = h2.b.c(aVar, ((Number) z8.p0.j(this.f12347i, aVar)).intValue(), iRound);
        }
        map.put(aVar, Integer.valueOf(iRound));
    }

    protected abstract long d(__NativeAlias_h1_bf2635 h1Var, long j10);

    protected abstract Map e(__NativeAlias_h1_bf2635 h1Var);

    public final b f() {
        return this.f12339a;
    }

    public final boolean g() {
        return this.f12340b;
    }

    public final Map h() {
        return this.f12347i;
    }

    protected abstract int i(__NativeAlias_h1_bf2635 h1Var, h2.a aVar);

    public final boolean j() {
        return this.f12341c || this.f12343e || this.f12344f || this.f12345g;
    }

    public final boolean k() {
        o();
        return this.f12346h != null;
    }

    public final boolean l() {
        return this.f12342d;
    }

    public final void m() {
        this.f12340b = true;
        b bVarN = this.f12339a.N();
        if (bVarN == null) {
            return;
        }
        if (this.f12341c) {
            bVarN.k0();
        } else if (this.f12343e || this.f12342d) {
            bVarN.requestLayout();
        }
        if (this.f12344f) {
            this.f12339a.k0();
        }
        if (this.f12345g) {
            this.f12339a.requestLayout();
        }
        bVarN.h().m();
    }

    public final void n() {
        this.f12347i.clear();
        this.f12339a.Q(new C0228a(this));
        this.f12347i.putAll(e(this.f12339a.L()));
        this.f12340b = false;
    }

    public final void o() {
        b bVar;
        a aVarH;
        a aVarH2;
        if (j()) {
            bVar = this.f12339a;
        } else {
            b bVarN = this.f12339a.N();
            if (bVarN == null) {
                return;
            }
            bVar = bVarN.h().f12346h;
            if (bVar == null || !bVar.h().j()) {
                b bVar2 = this.f12346h;
                if (bVar2 == null || bVar2.h().j()) {
                    return;
                }
                b bVarN2 = bVar2.N();
                if (bVarN2 != null && (aVarH2 = bVarN2.h()) != null) {
                    aVarH2.o();
                }
                b bVarN3 = bVar2.N();
                bVar = (bVarN3 == null || (aVarH = bVarN3.h()) == null) ? null : aVarH.f12346h;
            }
        }
        this.f12346h = bVar;
    }

    public final void p() {
        this.f12340b = true;
        this.f12341c = false;
        this.f12343e = false;
        this.f12342d = false;
        this.f12344f = false;
        this.f12345g = false;
        this.f12346h = null;
    }

    public final void q(boolean z10) {
        this.f12343e = z10;
    }

    public final void r(boolean z10) {
        this.f12345g = z10;
    }

    public final void s(boolean z10) {
        this.f12344f = z10;
    }

    public final void t(boolean z10) {
        this.f12342d = z10;
    }

    public final void u(boolean z10) {
        this.f12341c = z10;
    }

    private a(b bVar) {
        this.f12339a = bVar;
        this.f12340b = true;
        this.f12347i = new HashMap();
    }
}
